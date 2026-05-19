import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class UdpClient {
    private static final String DEFAULT_HOST = "127.0.0.1";
    private static final int DEFAULT_PORT = 9876;
    private static final int TIMEOUT_MS = 5000;
    private static final int MAX_PACKET_SIZE = 4096;

    public static void main(String[] args) {
        String host = DEFAULT_HOST;
        int port = DEFAULT_PORT;

        if (args.length >= 1) {
            host = args[0];
        }
        if (args.length >= 2) {
            port = Integer.parseInt(args[1]);
        }

        try (Scanner scanner = new Scanner(System.in); DatagramSocket socket = new DatagramSocket()) {
            socket.setSoTimeout(TIMEOUT_MS);
            InetAddress serverAddress = InetAddress.getByName(host);

            System.out.println("UDP client. Server: " + host + ":" + port);
            System.out.println("Enter x y z (example: 1 2 3). Type 'exit' to quit.");

            while (true) {
                System.out.print("> ");
                if (!scanner.hasNext()) {
                    break;
                }
                String first = scanner.next();
                if (first.equalsIgnoreCase("exit")) {
                    break;
                }

                String second = scanner.next();
                String third = scanner.next();

                String payload = (first + ";" + second + ";" + third).replace(',', '.');
                byte[] sendBytes = payload.getBytes(StandardCharsets.UTF_8);
                DatagramPacket request = new DatagramPacket(sendBytes, sendBytes.length, serverAddress, port);
                socket.send(request);

                byte[] recvBuffer = new byte[MAX_PACKET_SIZE];
                DatagramPacket response = new DatagramPacket(recvBuffer, recvBuffer.length);
                socket.receive(response);

                String responseText = new String(response.getData(), response.getOffset(), response.getLength(), StandardCharsets.UTF_8);
                System.out.println("Response: " + responseText);
            }
        } catch (Exception ex) {
            System.err.println("Client failed: " + ex.getMessage());
        }
    }
}
