import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;

public class UdpServer {
    private static final int DEFAULT_PORT = 9876;
    private static final int MAX_PACKET_SIZE = 4096;
    private static final String OUT_FILE = "results.txt";

    public static void main(String[] args) {
        int port = DEFAULT_PORT;
        if (args.length >= 1) {
            port = Integer.parseInt(args[0]);
        }

        try (DatagramSocket socket = new DatagramSocket(port)) {
            byte[] receiveBuffer = new byte[MAX_PACKET_SIZE];
            System.out.println("UDP server started on port " + port);

            while (true) {
                DatagramPacket request = new DatagramPacket(receiveBuffer, receiveBuffer.length);
                socket.receive(request);

                String requestText = new String(request.getData(), request.getOffset(), request.getLength(), StandardCharsets.UTF_8).trim();
                InetAddress clientAddress = request.getAddress();
                int clientPort = request.getPort();

                String responseText;
                try {
                    double[] xyz = parseXyz(requestText);
                    double x = xyz[0];
                    double y = xyz[1];
                    double z = xyz[2];

                    double omega = computeOmega(x, y, z);
                    responseText = Double.toString(omega);

                    appendToFile(x, y, z, omega);
                } catch (Exception ex) {
                    responseText = "ERROR: " + ex.getMessage();
                }

                byte[] sendBytes = responseText.getBytes(StandardCharsets.UTF_8);
                DatagramPacket response = new DatagramPacket(sendBytes, sendBytes.length, clientAddress, clientPort);
                socket.send(response);
            }
        } catch (Exception ex) {
            System.err.println("Server failed: " + ex.getMessage());
        }
    }

    private static double[] parseXyz(String text) {
        // Format: x;y;z (separator ';' or whitespace)
        String normalized = text.replace(',', '.');
        String[] parts = normalized.split("[;\\s]+",
                -1);
        if (parts.length < 3) {
            throw new IllegalArgumentException("Expected 3 numbers: x;y;z");
        }

        double x = Double.parseDouble(parts[0]);
        double y = Double.parseDouble(parts[1]);
        double z = Double.parseDouble(parts[2]);
        return new double[]{x, y, z};
    }

    private static double computeOmega(double x, double y, double z) {
        // Formula from the task image (interpreted):
        // ω = 6 + [ e^(x - sin(y)) / ( y + tan(x^2) / ( x^7 / (y + x/z) ) ) ] * (1 + cot(z/100)^7)^(sqrt(|y| + 3))
        double numerator = Math.exp(x - Math.sin(y));

        double yz = y + x / z;
        if (Double.isNaN(yz) || Double.isInfinite(yz) || yz == 0.0) {
            throw new ArithmeticException("Invalid denominator: (y + x/z)");
        }

        double x7 = Math.pow(x, 7);
        if (x7 == 0.0) {
            throw new ArithmeticException("Invalid denominator: x^7");
        }

        double inner = x7 / yz;
        if (inner == 0.0) {
            throw new ArithmeticException("Invalid denominator: x^7 / (y + x/z)");
        }

        double tanx2 = Math.tan(x * x);
        double denom = y + tanx2 / inner;
        if (denom == 0.0) {
            throw new ArithmeticException("Invalid denominator: y + tan(x^2) / (x^7 / (y + x/z))");
        }

        double base = numerator / denom;

        double t = Math.tan(z / 100.0);
        if (t == 0.0) {
            throw new ArithmeticException("cot(z/100) undefined (tan(z/100)=0)");
        }
        double cot = 1.0 / t;
        double factorBase = 1.0 + Math.pow(cot, 7);

        double exponent = Math.sqrt(Math.abs(y) + 3.0);
        double factor = Math.pow(factorBase, exponent);

        return 6.0 + base * factor;
    }

    private static void appendToFile(double x, double y, double z, double omega) throws IOException {
        String line = LocalDateTime.now() + " x=" + x + " y=" + y + " z=" + z + " omega=" + omega;
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OUT_FILE, true))) {
            writer.write(line);
            writer.newLine();
        }
    }
}
