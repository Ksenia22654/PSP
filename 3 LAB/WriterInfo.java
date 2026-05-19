public class WriterInfo {
    
    public static void printProductInfo(MilkProduct product) {
        System.out.println("=== Информация о продукте ===");
        System.out.println("Тип: " + product.getProductType());
        System.out.println(product);
        System.out.println("Производитель: " + product.getManufacturer());
        System.out.println("Содержание белка: " + product.getProteinContent() + " г");
        System.out.println("Жирность: " + product.getFatContent() + "%");
        System.out.println("Срок годности: " + product.getExpirationDate());
        System.out.println();
    }
    
    public static void printAllProducts(MilkProduct[] products) {
        System.out.println("========== ВСЕ ПРОДУКТЫ ==========");
        for (int i = 0; i < products.length; i++) {
            System.out.println("Продукт #" + (i + 1));
            printProductInfo(products[i]);
        }
    }
    
    public static void printConstructorsDemo() {
        System.out.println("========== ДЕМОНСТРАЦИЯ КОНСТРУКТОРОВ ==========\n");
        
        // Yogurt (B) - абстрактный класс, демонстрируем его наследников (C и D)
        System.out.println("--- ПИТЬЕВОЙ ЙОГУРТ ---");
        DrinkingYogurt yogurt1 = new DrinkingYogurt(); // по умолчанию
        System.out.println("Конструктор по умолчанию:");
        WriterInfo.printProductInfo(yogurt1);
        
        DrinkingYogurt yogurt2 = new DrinkingYogurt("малина", 0.5); // с частью параметров
        System.out.println("Конструктор с частью параметров (вкус, объем):");
        WriterInfo.printProductInfo(yogurt2);

        System.out.println("--- ЙОГУРТ В СТАКАНЧИКЕ ---");
        CupYogurt yogurt3 = new CupYogurt(); // по умолчанию
        System.out.println("Конструктор по умолчанию:");
        WriterInfo.printProductInfo(yogurt3);
        
        CupYogurt yogurt4 = new CupYogurt("черника", 0.2); // с частью параметров
        System.out.println("Конструктор с частью параметров (вкус, объем):");
        WriterInfo.printProductInfo(yogurt4);
        
        // Curd - демонстрация всех конструкторов
        System.out.println("--- ТВОРОГ ---");
        Curd curd1 = new Curd(); // по умолчанию
        System.out.println("Конструктор по умолчанию:");
        WriterInfo.printProductInfo(curd1);
        
        Curd curd2 = new Curd(0.5, true); // с частью параметров
        System.out.println("Конструктор с частью параметров (масса, зернистость):");
        WriterInfo.printProductInfo(curd2);
        
        // Kefir - демонстрация всех конструкторов
        System.out.println("--- КЕФИР ---");
        Kefir kefir1 = new Kefir(); // по умолчанию
        System.out.println("Конструктор по умолчанию:");
        WriterInfo.printProductInfo(kefir1);
        
        Kefir kefir2 = new Kefir(1.5, 2.5e7); // с частью параметров
        System.out.println("Конструктор с частью параметров (объем, бифидобактерии):");
        WriterInfo.printProductInfo(kefir2);
    }
}