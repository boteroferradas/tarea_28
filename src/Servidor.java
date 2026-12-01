import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class Servidor {
    public static void main(String[] args) throws IOException {
        try {
            ServerSocket servidor = new ServerSocket(6666);

            while (true) {
                System.out.println("Esperando conexiones...");

                try (Socket cliente = servidor.accept();
                     BufferedReader entrada = new BufferedReader(new InputStreamReader(cliente.getInputStream()));
                     PrintWriter salida = new PrintWriter(cliente.getOutputStream(), true)
                ) {
                    System.out.println("Conectado desde " + cliente.getInetAddress());

                    Random random = new Random();

                    int randomNum = random.nextInt(1, 101);
                    int intentos = 0;

                    while (true) {
                        String texto = entrada.readLine();

                        if (texto == null) {
                            System.out.println("El cliente se ha desconectado inesperadamente");
                            break;
                        }

                        texto = texto.trim();

                        if (texto.equalsIgnoreCase("adios")) {
                            salida.println("OK, hasta luego");
                            break;

                        } else if (!esNumero(texto)) {
                            salida.println("ERR Comando no válido");

                        } else if (esNumero(texto)) {
                            int numero = Integer.parseInt(texto.trim());

                            if (numero > randomNum) {
                                intentos++;
                                salida.println("MAYOR en " + intentos);
                            } else if (numero < randomNum) {
                                intentos++;
                                salida.println("MENOR en " + intentos);
                            } else {
                                intentos++;
                                salida.println("ACIERTO en " + intentos);
                                randomNum = random.nextInt(1, 101);
                                intentos = 0;
                            }
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("No se pudo iniciar el servidor en el puerto 6666: " + e.getMessage());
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