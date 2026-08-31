public class Items {
    protected String name;
    protected double price;
    protected int quantity;

    Items(String name, double price, int quantity) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be greater than 0.");
        }
        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than 0.");
        }
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public double calculatePrice() {
        return price * quantity;
    }
}
