public class Curd implements MilkProduct, Object {
    private final java.time.LocalDate expirationDate;
    private final double proteinContent;
    private final double fatContent;
    private final double mass;
    private final boolean isGrainy;

    // Конструктор с полным набором параметров
    public Curd(java.time.LocalDate expirationDate, double proteinContent, double fatContent,
                double mass, boolean isGrainy) {
        if (proteinContent < 0 || fatContent < 0) {
            throw new IllegalArgumentException("Содержание белка и жирность не могут быть отрицательными");
        }
        if (expirationDate != null && expirationDate.isBefore(java.time.LocalDate.now())) {
            throw new IllegalArgumentException("Срок годности не может быть в прошлом");
        }
        if (mass <= 0) {
            throw new IllegalArgumentException("Масса должна быть положительной");
        }
        this.expirationDate = expirationDate;
        this.proteinContent = proteinContent;
        this.fatContent = fatContent;
        this.mass = mass;
        this.isGrainy = isGrainy;
    }

    // Конструктор с частью параметров
    public Curd(double mass, boolean isGrainy) {
        this(java.time.LocalDate.now().plusDays(7), 18.0, 5.0, mass, isGrainy);
    }

    // Конструктор по умолчанию
    public Curd() {
        this(java.time.LocalDate.now().plusDays(7), 18.0, 5.0, 0.25, false);
    }

    public double getMass() {
        return mass;
    }

    public boolean isGrainy() {
        return isGrainy;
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
        return "ИП \"Деревенский творог\"";
    }

    @Override
    public void print() {
        System.out.println(toString());
    }

    @Override
    public String getProductType() {
        return "Творог";
    }

    @Override
    public String toString() {
        return String.format("Творог [Срок годности: %s, Белки: %.1f г, Жирность: %.1f%%, Масса: %.2f кг, Зернистый: %s]",
                expirationDate, proteinContent, fatContent, mass, isGrainy ? "да" : "нет");
    }
}