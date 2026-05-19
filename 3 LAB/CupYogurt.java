public class CupYogurt extends Yogurt {
    // Конструктор с полным набором параметров
    public CupYogurt(java.time.LocalDate expirationDate, double proteinContent, double fatContent,
                     String flavor, double volume, boolean isThermized) {
        super(expirationDate, proteinContent, fatContent, flavor, volume, isThermized);
    }

    // Конструктор с частью параметров
    public CupYogurt(String flavor, double volume) {
        super(flavor, volume);
    }

    // Конструктор по умолчанию
    public CupYogurt() {
        super();
    }

    @Override
    public String Производитель() {
        return "ООО \"Йогуртный Мир\"";
    }

    @Override
    public void print() {
        System.out.println(toString());
    }

    @Override
    public String getProductType() {
        return "Йогурт в стаканчике";
    }
}
