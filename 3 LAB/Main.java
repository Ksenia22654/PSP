import java.io.Console;
import java.io.PrintStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;

public class Main {
    public static void main(String[] args) {
        // Настройка кодировки для консоли
        try {
            Console console = System.console();
            String consoleEncoding = (console != null)
                    ? console.charset().name()
                    : Charset.defaultCharset().name();
            System.setOut(new PrintStream(System.out, true, consoleEncoding));
        } catch (UnsupportedEncodingException e) {
            System.err.println("Ошибка настройки кодировки: " + e.getMessage());
        }

        System.out.println("========== ДЕМОНСТРАЦИЯ РАБОТЫ С МОЛОЧНЫМИ ПРОДУКТАМИ ==========\n");

        // Демонстрация всех типов конструкторов
        WriterInfo.printConstructorsDemo();

        // Создаем продукты с полным набором параметров
        System.out.println("========== ПРОДУКТЫ С ПОЛНЫМ НАБОРОМ ПАРАМЕТРОВ ==========\n");

        DrinkingYogurt yogurt = new DrinkingYogurt(
                java.time.LocalDate.now().plusDays(14),
                3.5, 2.5,
                "Клубничный", 0.4, true
        );

        CupYogurt cupYogurt = new CupYogurt(
                java.time.LocalDate.now().plusDays(14),
                3.5, 2.5,
                "Черничный", 0.2, false
        );

        Curd curd = new Curd(
                java.time.LocalDate.now().plusDays(7),
                18.0, 5.0,
                0.25, true
        );

        Kefir kefir = new Kefir(
                java.time.LocalDate.now().plusDays(10),
                3.0, 2.5,
                1.0, 1.0e7
        );

        // Используем WriterInfo для вывода информации
        MilkProduct[] products = {yogurt, cupYogurt, curd, kefir};
        WriterInfo.printAllProducts(products);

        // Демонстрация специфических характеристик
        System.out.println("========== СПЕЦИФИЧЕСКИЕ ХАРАКТЕРИСТИКИ ==========");
        System.out.println("Вкус питьевого йогурта: " + yogurt.getFlavor());
        System.out.println("Питьевой йогурт термизирован: " + (yogurt.isThermized() ? "да" : "нет"));
        System.out.println("Вкус йогурта в стаканчике: " + cupYogurt.getFlavor());
        System.out.println("Творог зернистый: " + (curd.isGrainy() ? "да" : "нет"));
        System.out.println("Объем кефира: " + kefir.getVolume() + " л");
        System.out.println("Количество бифидобактерий в кефире: " + kefir.getBifidobacteriaCount() + " КОЕ/г");
    }
}