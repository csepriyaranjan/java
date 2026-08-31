import java.util.Scanner;
class SuperMarket {

    public static final Double DISCOUNT = 0.10;
    public static final int DISCOUNT_PRICE = 1000;


    public static double getDiscount(double price) {
        if (price >= DISCOUNT_PRICE) {
            return price * DISCOUNT;
        } else {
            return 0.0;
        }
    }
    public static void main(String[] args) {

        Mouse mouse = new Mouse(20.0, 10);
        Laptop laptop = new Laptop(50000.0, 5);
        Book book = new Book(50.0, 20);
        Bag bag = new Bag(500.0, 8);

        TotalPrice totalPrice = new TotalPrice();

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("---------------------");
            System.out.println("Main Menu");
            System.out.println("1. Mouse");
            System.out.println("2. Laptop");
            System.out.println("3. Book");
            System.out.println("4. Bag");
            System.out.println("5. Check Bill");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            if (choice == 6) {
                System.out.println("Exiting...");
                return;
            }

            switch (choice) {
                case 1:
                    mouse.Menu(totalPrice);
                    break;
                case 2:
                    laptop.Menu(totalPrice);
                    break;
                case 3:
                    book.Menu(totalPrice);
                    break;
                case 4:
                    bag.Menu(totalPrice);
                    break;
                case 5:
                    System.out.println("------------------------------");
                    System.out.println("Total Price: " + totalPrice.price);
                    break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
    }
}