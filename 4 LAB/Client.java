import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {
    private static final String HOST = "127.0.0.1";
    private static final int PORT = 12345;

    public static void main(String[] args) {
        try (BufferedReader console = new BufferedReader(new InputStreamReader(System.in))) {
            System.out.print("Введите запрос (любая строка) и нажмите Enter: ");
            String request = console.readLine();
            if (request == null || request.isBlank()) {
                request = "calc";
            }

            try (Socket socket = new Socket(HOST, PORT);
                 BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {

                out.println(request);

                String response = in.readLine();
                if (response == null) {
                    System.out.println("Сервер закрыл соединение без ответа");
                    return;
                }
                System.out.println("Ответ сервера: " + response);
            }
        } catch (IOException e) {
            System.err.println("Ошибка клиента: " + e.getMessage());
        }
    }
}
