public class Drink extends Items {
    private final double size;
    public final static double COKE_PRICE = 2.0;
    public final static double PEPSI_PRICE = 2.0;
    public final static double SPRITE_PRICE = 2.0;

    public Drink(String name, double price, int quantity, double size) {
        super(name, price, quantity);

        if (size <= 0) {
            throw new IllegalArgumentException("Size must be greater than 0.");
        }
        Drink.validateSize(size);
        this.size = size;
    }

    public double getSize() {
        return size;
    }

    public double calculatePrice(double size) {
        price = super.calculatePrice();
        if (size <= 0) {
            throw new IllegalArgumentException("Size must be greater than 0.");
        }
        return price * size; 
    }


    public static void validateSize(double size) {
        if (!(size == 1.0 || size == 1.5 || size == 2.0)) {
            throw new IllegalArgumentException("Size must be between 1.0 L and 2.0 L.");
        }
    }
    
}
