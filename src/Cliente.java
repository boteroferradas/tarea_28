import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) throws IOException {
        try (Socket socket = new Socket("localhost", 6666);
             BufferedReader entrada = new BufferedReader(new InputStreamReader(socket.getInputStream(), StandardCharsets.UTF_8));
             PrintWriter salida = new PrintWriter(socket.getOutputStream(),true, StandardCharsets.UTF_8);
             Scanner teclado = new Scanner(System.in, StandardCharsets.UTF_8)
        ) {

            while (true) {
                System.out.println("Intenta adivinar el numero del 1 al 100 (escribe ADIOS para salir): ");
                String intento = teclado.nextLine();

                if (intento.isEmpty()){
                    continue;
                }

                salida.println(intento);

                try {
                    String respuesta = entrada.readLine();

                    if (respuesta == null) {
                        System.out.println("El servidor ha cerrado la conexion");
                        break;
                    }
                    System.out.println(respuesta);

                    if (intento.equalsIgnoreCase("adios") && respuesta.equalsIgnoreCase("ok, hasta luego")) {
                        break;
                    }

                } catch (SocketTimeoutException e) {
                    System.out.println("Sin respuesta: se perdió el paquete o el servidor no está");
                }
            }
        }
    }
}
