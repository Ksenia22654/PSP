public interface MilkProduct {
    java.time.LocalDate getExpirationDate();

    double getProteinContent();

    double getFatContent();

    String Производитель();

    default String getManufacturer() {
        return Производитель();
    }

    default String getProductType() {
        return "Молочный продукт";
    }
}