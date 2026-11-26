import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) throws IOException {
        try (DatagramSocket socket = new DatagramSocket();
             Scanner teclado = new Scanner(System.in)) {

            socket.setSoTimeout(2000);
            InetAddress servidor = InetAddress.getByName("localhost");
            byte[] buffer = new byte[1024];

            while (true) {
                System.out.println("Intenta adivinar el numero del 1 al 100 (escribe ADIOS para salir): ");
                String entrada = teclado.nextLine();
                byte[] datos = entrada.getBytes(StandardCharsets.UTF_8);

                if (entrada.isEmpty()){
                    continue;
                }
                socket.send(new DatagramPacket(datos, datos.length, servidor, 5555));

                DatagramPacket respuesta = new DatagramPacket(buffer, buffer.length);

                try {
                    socket.receive(respuesta);
                    System.out.println(new String(buffer, 0, respuesta.getLength(), StandardCharsets.UTF_8));
                } catch (SocketTimeoutException e) {
                    System.out.println("Sin respuesta: se perdió el paquete o el servidor no está");
                }

                if (entrada.equalsIgnoreCase("adios")) {
                    break;
                }
            }
        }
    }
}
