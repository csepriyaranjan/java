public class Bill {
    String customerId;
    Items[] items;
    double totalAmount = 0.0;

    public void generateBill(String customerId, Items[] items) {
        this.customerId = customerId;
        this.items = items;
        System.out.println("----- Bill -----");
        System.out.println("Customer ID: " + customerId);
        System.out.println("Items Purchased:");
        for (Items item : items) {
            if (item == null) {
                continue;
            }
            if (item instanceof Pizza) {
                Pizza pizza = (Pizza) item;
                System.out.println("Pizza Name: " + pizza.name + ", Size: " + pizza.getSize() + ", Quantity: " + pizza.quantity + ", Price: $" + pizza.price);
                totalAmount += pizza.calculatePrice(pizza.getSize());
            } 
            else if (item instanceof Burger) {
                Burger burger = (Burger) item;
                System.out.println("Burger Name: " + burger.name + ", Type: " + burger.getType() + ", Quantity: " + burger.quantity + ", Price: $" + burger.price);
                totalAmount += burger.calculatePrice(burger.getType());
            } else if (item instanceof Drink) {
                Drink drink = (Drink) item;
                System.out.println("Drink Name: " + drink.name + ", Size: " + drink.getSize() + "L" + ", Quantity: " + drink.quantity + ", Price: $" + drink.price   );
                totalAmount += drink.calculatePrice(drink.getSize());
            }else {
                System.out.println("Unknown item type.");
            }
            
        }
        System.out.println("Total Amount: $" + totalAmount);
    }
    public String getCustomerId() {
        return customerId;
    }
    public double getTotalAmount() {
        return totalAmount;
    }
}
