public class Kefir implements MilkProduct, Object {
    private final java.time.LocalDate expirationDate;
    private final double proteinContent;
    private final double fatContent;
    private final double volume;
    private final double bifidobacteriaCount;

    // Конструктор с полным набором параметров
    public Kefir(java.time.LocalDate expirationDate, double proteinContent, double fatContent,
                 double volume, double bifidobacteriaCount) {
        if (proteinContent < 0 || fatContent < 0) {
            throw new IllegalArgumentException("Содержание белка и жирность не могут быть отрицательными");
        }
        if (expirationDate != null && expirationDate.isBefore(java.time.LocalDate.now())) {
            throw new IllegalArgumentException("Срок годности не может быть в прошлом");
        }
        if (volume <= 0) {
            throw new IllegalArgumentException("Объем должен быть положительным");
        }
        if (bifidobacteriaCount < 0) {
            throw new IllegalArgumentException("Количество бифидобактерий не может быть отрицательным");
        }
        this.expirationDate = expirationDate;
        this.proteinContent = proteinContent;
        this.fatContent = fatContent;
        this.volume = volume;
        this.bifidobacteriaCount = bifidobacteriaCount;
    }

    // Конструктор с частью параметров
    public Kefir(double volume, double bifidobacteriaCount) {
        this(java.time.LocalDate.now().plusDays(10), 3.0, 2.5, volume, bifidobacteriaCount);
    }

    // Конструктор по умолчанию
    public Kefir() {
        this(java.time.LocalDate.now().plusDays(10), 3.0, 2.5, 1.0, 1.0e7);
    }

    public double getVolume() {
        return volume;
    }

    public double getBifidobacteriaCount() {
        return bifidobacteriaCount;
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
    public String Производитель() {
        return "АО \"Кефирная Традиция\"";
    }

    @Override
    public void print() {
        System.out.println(toString());
    }

    @Override
    public String getProductType() {
        return "Кефир";
    }

    @Override
    public String toString() {
        return String.format("Кефир [Срок годности: %s, Белки: %.1f г, Жирность: %.1f%%, Объем: %.2f л, Бифидобактерии: %.1e КОЕ/г]",
                expirationDate, proteinContent, fatContent, volume, bifidobacteriaCount);
    }
}