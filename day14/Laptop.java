import java.util.Scanner;

public class Laptop {
     double price;
    int quantity;

    Laptop(double price, int quantity) {
        this.price = price;
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void getDetails() {
        System.out.println("Laptop Details:");
        System.out.println("Price: " + this.price);
        System.out.println("Quantity: " + this.quantity);
    }

    public void Menu(TotalPrice totalPrice){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Laptop Menu");
        
        while (true) {
            System.out.println("---------------------");
            this.getDetails();
            System.out.println("---------------------");
            System.out.println("1. Buy Laptop");
            System.out.println("2. Check Discount");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            if (choice == 3) {
                System.out.println("Exiting Laptop Menu...");
                return;
            }
            
            switch (choice) {
                case 1:
                    System.out.println("Enter quantity to buy:");
                    int buyQuantity = scanner.nextInt();
                    if (buyQuantity <= this.quantity) {
                        this.quantity -= buyQuantity;
                        double total = buyQuantity * this.price - SuperMarket.getDiscount(this.price);
                        System.out.println("You bought " + buyQuantity + " books.");
                        System.out.println("You have to pay " + total);

                        totalPrice.addToTotal(total);

                    } else {
                        System.out.println("Not enough stock available.");
                    }
                    break;
                case 2:
                    double discount = SuperMarket.getDiscount(this.price);
                    System.out.println("Discount on Laptop: " + discount);
                    break;
                case 3:
                    System.out.println("Exiting Laptop Menu...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        }

    }
}
