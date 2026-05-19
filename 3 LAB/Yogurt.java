public abstract class Yogurt implements MilkProduct, Object {
    private final java.time.LocalDate expirationDate;
    private final double proteinContent;
    private final double fatContent;
    private final String flavor;
    private final double volume;
    private final boolean isThermized;

    // Конструктор с полным набором параметров
    public Yogurt(java.time.LocalDate expirationDate, double proteinContent, double fatContent,
                  String flavor, double volume, boolean isThermized) {
        if (proteinContent < 0 || fatContent < 0) {
            throw new IllegalArgumentException("Содержание белка и жирность не могут быть отрицательными");
        }
        if (expirationDate != null && expirationDate.isBefore(java.time.LocalDate.now())) {
            throw new IllegalArgumentException("Срок годности не может быть в прошлом");
        }
        if (volume <= 0) {
            throw new IllegalArgumentException("Объем должен быть положительным");
        }
        this.expirationDate = expirationDate;
        this.proteinContent = proteinContent;
        this.fatContent = fatContent;
        this.flavor = flavor;
        this.volume = volume;
        this.isThermized = isThermized;
    }

    // Конструктор с частью параметров
    public Yogurt(String flavor, double volume) {
        this(java.time.LocalDate.now().plusDays(14), 3.5, 2.5, flavor, volume, false);
    }

    // Конструктор по умолчанию
    public Yogurt() {
        this(java.time.LocalDate.now().plusDays(14), 3.5, 2.5, "натуральный", 0.4, false);
    }

    public String getFlavor() {
        return flavor;
    }

    public double getVolume() {
        return volume;
    }

    public boolean isThermized() {
        return isThermized;
    }

    @Override
    public java.time.LocalDate getExpirationDate() {
        return expirationDate;
    }

    @Override
    public double getProteinContent() {
        return proteinContent;
    }

    @Override
    public double getFatContent() {
        return fatContent;
    }

    @Override
    public abstract String Производитель();

    @Override
    public abstract void print();

    @Override
    public String getProductType() {
        return "Йогурт";
    }

    @Override
    public String toString() {
        return String.format("Йогурт [Срок годности: %s, Белки: %.1f г, Жирность: %.1f%%, Вкус: %s, Объем: %.2f л, Термизирован: %s]",
                expirationDate, proteinContent, fatContent, flavor, volume, isThermized ? "да" : "нет");
    }
}