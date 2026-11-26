import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class Servidor {
    public static void main(String[] args) throws IOException {
        try (DatagramSocket socket = new DatagramSocket(5555)) { // buzón en el 5555
            byte[] buffer = new byte[1024];

            Random random = new Random();

            int randomNum = random.nextInt(1, 101);
            int intentos = 0;

            while (true) {
                DatagramPacket recibido = new DatagramPacket(buffer, buffer.length);
                socket.receive(recibido);

                String texto = new String(recibido.getData(), 0, recibido.getLength(), StandardCharsets.UTF_8).trim();

                if (texto.equalsIgnoreCase("adios")){
                    byte[] resp = ("OK Hasta luego\n").getBytes(StandardCharsets.UTF_8);
                    socket.send(new DatagramPacket(resp, resp.length, recibido.getAddress(), recibido.getPort()));
                    break;
                }

                else if (!esNumero(texto)) {
                    byte[] resp = ("ERR Comando no válido\n").getBytes(StandardCharsets.UTF_8);
                    socket.send(new DatagramPacket(resp, resp.length, recibido.getAddress(), recibido.getPort()));
                }

                else if (esNumero(texto)) {
                    int numero = Integer.parseInt(texto.trim());

                    if (numero > randomNum) {
                        intentos++;
                        byte[] resp = ("MAYOR en " + intentos + "\n").getBytes(StandardCharsets.UTF_8);
                        socket.send(new DatagramPacket(resp, resp.length, recibido.getAddress(), recibido.getPort()));
                    }
                    else if (numero < randomNum) {
                        intentos++;
                        byte[] resp = ("MENOR en " + intentos + "\n").getBytes(StandardCharsets.UTF_8);
                        socket.send(new DatagramPacket(resp, resp.length, recibido.getAddress(), recibido.getPort()));
                    }
                    else {
                        byte[] resp = ("ACIERTO en " + intentos +  "\n").getBytes(StandardCharsets.UTF_8);
                        socket.send(new DatagramPacket(resp, resp.length, recibido.getAddress(), recibido.getPort()));
                        randomNum = random.nextInt(1, 101);
                        intentos = 0;
                    }
                }
            }
        }
    }

    private static boolean esNumero(String str) {
        if (str == null || str.isBlank()) {
            return false;
        }
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}