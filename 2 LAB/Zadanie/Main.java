public class Main {
    public static void main(String[] args) {
        Cafeteria cafeteria = new Cafeteria("Cafeteria");

        cafeteria.addToMenu(new Food("Borscht", new java.math.BigDecimal("4.20")));
        cafeteria.addToMenu(new Drink("Tea", new java.math.BigDecimal("1.50"), true));
 
        Order order = new Order("Ivanov");
        order.add(cafeteria.find("Borscht"));
        order.add(cafeteria.find("Tea"));

        PaymentMethod payment = new CardPayment("4276****1234");
        java.math.BigDecimal total = order.total();

        System.out.println(cafeteria);
        System.out.println(order);
        System.out.println(payment.pay(total));
    }
}

interface PaymentMethod {
    String pay(java.math.BigDecimal amount);
}

abstract class MenuItem {
    private final String name;
    private final java.math.BigDecimal price;

    protected MenuItem(String name, java.math.BigDecimal price) {
        this.name = requireNonBlank(name);
        this.price = requireNonNegative(price);
    }

    public final String getName() {
        return name;
    }

    public final java.math.BigDecimal getPrice() {
        return price;
    }

    public abstract String kind();

    @Override
    public String toString() {
        return kind() + "{" + "name='" + name + '\'' + ", price=" + price + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MenuItem menuItem = (MenuItem) o;
        return name.equals(menuItem.name) && price.compareTo(menuItem.price) == 0;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, price.stripTrailingZeros(), getClass());
    }

    protected static String requireNonBlank(String s) {
        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException("String must not be blank");
        }
        return s;
    }

    protected static java.math.BigDecimal requireNonNegative(java.math.BigDecimal v) {
        if (v == null) {
            throw new IllegalArgumentException("Price must not be null");
        }
        if (v.compareTo(java.math.BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price must be non-negative");
        }
        return v;
    }
}

final class Food extends MenuItem {
    public Food(String name, java.math.BigDecimal price) {
        super(name, price);
    }

    @Override
    public String kind() {
        return "Food";
    }

    @Override
    public String toString() {
        return super.toString();
    }

    @Override
    public boolean equals(Object o) {
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}

final class Drink extends MenuItem {
    private final boolean hot;

    public Drink(String name, java.math.BigDecimal price, boolean hot) {
        super(name, price);
        this.hot = hot;
    }

    public boolean isHot() {
        return hot;
    }

    @Override
    public String kind() {
        return "Drink";
    }

    @Override
    public String toString() {
        return super.toString().replace("}", ", hot=" + hot + "}");
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        Drink drink = (Drink) o;
        return hot == drink.hot;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(super.hashCode(), hot);
    }
}

final class Order {
    private final String customer;
    private final java.util.List<MenuItem> items = new java.util.ArrayList<>();

    public Order(String customer) {
        this.customer = MenuItem.requireNonBlank(customer);
    }

    public void add(MenuItem item) {
        items.add(java.util.Objects.requireNonNull(item));
    }

    public java.util.List<MenuItem> getItems() {
        return java.util.Collections.unmodifiableList(items);
    }

    public java.math.BigDecimal total() {
        java.math.BigDecimal sum = java.math.BigDecimal.ZERO;
        for (MenuItem i : items) {
            sum = sum.add(i.getPrice());
        }
        return sum;
    }

    @Override
    public String toString() {
        return "Order{" + "customer='" + customer + '\'' + ", items=" + items + ", total=" + total() + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Order order = (Order) o;
        return customer.equals(order.customer) && items.equals(order.items);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(customer, items);
    }
}

final class Cafeteria {
    private final String name;
    private final java.util.List<MenuItem> menu = new java.util.ArrayList<>();

    public Cafeteria(String name) {
        this.name = MenuItem.requireNonBlank(name);
    }

    public void addToMenu(MenuItem item) {
        menu.add(java.util.Objects.requireNonNull(item));
    }

    public MenuItem find(String name) {
        String n = MenuItem.requireNonBlank(name);
        for (MenuItem item : menu) {
            if (item.getName().equalsIgnoreCase(n)) {
                return item;
            }
        }
        throw new IllegalArgumentException("Menu item not found: " + name);
    }

    @Override
    public String toString() {
        return "Cafeteria{" + "name='" + name + '\'' + ", menu=" + menu + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Cafeteria cafeteria = (Cafeteria) o;
        return name.equals(cafeteria.name) && menu.equals(cafeteria.menu);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(name, menu);
    }
}

final class CardPayment implements PaymentMethod {
    private final String card;

    public CardPayment(String card) {
        this.card = MenuItem.requireNonBlank(card);
    }

    @Override
    public String pay(java.math.BigDecimal amount) {
        return "Paid " + amount + " by card " + card;
    }

    @Override
    public String toString() {
        return "CardPayment{" + "card='" + card + '\'' + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CardPayment that = (CardPayment) o;
        return card.equals(that.card);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(card);
    }
}
