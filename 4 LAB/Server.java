import java.io.*;
import java.net.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Server {
    private static final int PORT = 12345;
    private static final String INPUT_FILE = "file1.txt";
    private static final String OUTPUT_FILE = "file2.txt";
    private static final String LOG_FILE = "server.log";
    
    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            log("Сервер запущен на порту " + PORT);
            System.out.println("Сервер запущен. Ожидание подключений...");
            
            while (true) {
                try (Socket clientSocket = serverSocket.accept();
                     BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                     PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
                    
                    log("Клиент подключен: " + clientSocket.getInetAddress());
                    
                    String clientRequest = in.readLine();
                    
                    double[][] matrix = readMatrixFromFile(INPUT_FILE);
                    if (matrix == null) {
                        String errorMsg = "Ошибка: не удалось прочитать матрицу из файла";
                        out.println(errorMsg);
                        log(errorMsg);
                        continue;
                    }
                    
                    int size = matrix.length;
                    log("Матрица размером " + size + "x" + size + " загружена из " + INPUT_FILE);
                    
                    double mainDiagAvg = calculateMainDiagonalAverage(matrix);
                    double secondaryDiagAvg = calculateSecondaryDiagonalAverage(matrix);
                    
                    log("Среднее главной диагонали: " + mainDiagAvg);
                    log("Среднее побочной диагонали: " + secondaryDiagAvg);
                
                    if (Math.abs(secondaryDiagAvg) < 1e-10) {
                        String errorMsg = "Ошибка: среднее побочной диагонали равно нулю";
                        out.println(errorMsg);
                        log(errorMsg);
                        continue;
                    }
                    
                    double ratio = mainDiagAvg / secondaryDiagAvg;
                    String result = "Отношение среднего главной диагонали к среднему побочной: " + ratio;
                    
                    out.println(result);
                    log("Результат отправлен клиенту: " + result);
                    
                    writeResultToFile(ratio, matrix, mainDiagAvg, secondaryDiagAvg);
                    log("Результат записан в " + OUTPUT_FILE);
                    
                } catch (IOException e) {
                    log("Ошибка при обработке клиента: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            log("Ошибка запуска сервера: " + e.getMessage());
        }
    }
    
    private static double[][] readMatrixFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            ArrayList<double[]> rows = new ArrayList<>();
            
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                
                String[] parts = line.split("\\s+");
                double[] row = new double[parts.length];
                for (int i = 0; i < parts.length; i++) {
                    row[i] = Double.parseDouble(parts[i]);
                }
                rows.add(row);
            }
            
            if (rows.isEmpty()) {
                log("Файл " + filename + " пуст");
                return null;
            }
            
            int cols = rows.get(0).length;
            for (double[] row : rows) {
                if (row.length != cols || row.length != rows.size()) {
                    log("Ошибка: матрица не является квадратной");
                    return null;
                }
            }
            
            double[][] matrix = new double[rows.size()][cols];
            for (int i = 0; i < rows.size(); i++) {
                matrix[i] = rows.get(i);
            }
            return matrix;
            
        } catch (FileNotFoundException e) {
            log("Файл " + filename + " не найден");
            return null;
        } catch (IOException | NumberFormatException e) {
            log("Ошибка чтения файла: " + e.getMessage());
            return null;
        }
    }
    
    private static double calculateMainDiagonalAverage(double[][] matrix) {
        int n = matrix.length;
        double sum = 0;
        for (int i = 0; i < n; i++) {
            sum += matrix[i][i];
        }
        return sum / n;
    }
    
    private static double calculateSecondaryDiagonalAverage(double[][] matrix) {
        int n = matrix.length;
        double sum = 0;
        for (int i = 0; i < n; i++) {
            sum += matrix[i][n - 1 - i];
        }
        return sum / n;
    }
    
    private static void writeResultToFile(double ratio, double[][] matrix, double mainAvg, double secondaryAvg) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(OUTPUT_FILE))) {
            writer.println("=== РЕЗУЛЬТАТ ОБРАБОТКИ МАТРИЦЫ ===");
            writer.println("Дата и время: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            writer.println();
            writer.println("Исходная матрица:");
            for (double[] row : matrix) {
                for (double val : row) {
                    writer.printf("%8.2f ", val);
                }
                writer.println();
            }
            writer.println();
            writer.println("Среднее главной диагонали: " + mainAvg);
            writer.println("Среднее побочной диагонали: " + secondaryAvg);
            writer.println("Отношение (главная/побочная): " + ratio);
        } catch (IOException e) {
            log("Ошибка записи в файл: " + e.getMessage());
        }
    }
    
    private static void log(String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String logEntry = "[" + timestamp + "] " + message;
        System.out.println(logEntry);
        
        try (FileWriter fw = new FileWriter(LOG_FILE, true);
             PrintWriter pw = new PrintWriter(fw)) {
            pw.println(logEntry);
        } catch (IOException e) {
            System.err.println("Ошибка записи в лог: " + e.getMessage());
        }
    }
}