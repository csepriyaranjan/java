public class Pizza extends Items {
    public final static  double MARGHERITA_BASEPRICE = 10;
    public final static double PEPPERONI_BASEPRICE = 12;
    public final static double VEGGIE_BASEPRICE = 11;


    private final String size;

    public Pizza(String name, double price, int quantity, String size) {
        super(name, price, quantity);
        Pizza.validateSize(size);
        this.size = size;
    }

    public String getSize() {
        return size;
    }
    
    public double calculatePrice(String size) {
        Pizza.validateSize(size);
        price = super.calculatePrice();
        if (size.equalsIgnoreCase("large")) {
            return price * 1.2; // 20% increase for large size
        } else if (size.equalsIgnoreCase("medium")) {
            return price * 1.1; // 10% increase for medium size
        } else {
            return price;
        }
    }

    public static void validateSize(String size) {
        if (!size.equalsIgnoreCase("small") && !size.equalsIgnoreCase("medium") && !size.equalsIgnoreCase("large")) {
            throw new IllegalArgumentException("Invalid size. Please choose small, medium, or large.");
        }
    }
}
