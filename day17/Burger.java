public class Burger extends Items {
    private final String type;
    public final static double CLASSIC_BEEF_PRICE = 8.0;
    public final static double Poultry_SEAFOOD_PRICE = 9.0;
    public final static double VEGETARIAN_PLANT_BASED_PRICE = 8.0;


    public Burger(String name, double price, int quantity, String type) {
        super(name, price, quantity);
        Burger.validateType(type);
        this.type = type;
    }

    public String getType() {
        return type;
    }

    public double calculatePrice(String type) {
        Burger.validateType(type);
        price = super.calculatePrice();
        if (type.equalsIgnoreCase("poultry")) {
            return price * 1.6; // 60% increase for poultry type
        } else if (type.equalsIgnoreCase("classic")) {
            return price * 1.3; // 30% increase for classic type
        } else {
            return price;
        }
    }

    public static void validateType(String type) {
        if (!type.equalsIgnoreCase("classic") && !type.equalsIgnoreCase("poultry") && !type.equalsIgnoreCase("vegetarian")) {
            throw new IllegalArgumentException("Invalid type. Please choose classic, poultry, or vegetarian.");
        }
    }

}
