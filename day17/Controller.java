import java.util.Scanner;

public class Controller {
    public static void main(String[] args) {
        Items[] items = new Items[10];
        Bank bank = new Bank();
        bank.addCustomer(new Customer("C001", "Alice", 1000.0, 1234));
        bank.addCustomer(new Customer("C002", "Bob", 500.0, 5678));
        int n = 0;

        Bill bill = new Bill();

        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Menu:");
            System.out.println("1. Pizza");
            System.out.println("2. Burger");
            System.out.println("3. Drink");
            System.out.println("4. Generate Bill");
            System.out.println("5. Payment");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            if (choice == 6) {
                break;
            }

            switch (choice) {
                case 1:
                    // Handle pizza selection
                    n = handlePizzaSelection(scanner, items, n);
                    break;
                case 2:
                    // Handle burger selection
                    n = handleBurgerSelection(scanner, items, n);
                    break;
                case 3:
                    // Handle drink selection
                    n = handleDrinkSelection(scanner, items, n);
                    break;

                case 4:
                    // Generate bill
                    System.out.print("Enter customer ID: ");
                    String customerId = scanner.next();
                    bill.generateBill(customerId, items);
                    break;
                case 5:
                    // Payment
                    handlePayment(scanner, items, n, bill, bank);
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }

    }

    private static int handlePizzaSelection(Scanner scanner, Items[] items, int n) {
        while (true) {
            System.out.println("Pizza Menu:");
            System.out.println("1. Margherita ");
            System.out.println("2. Pepperoni ");
            System.out.println("3. Veggie ");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            if (choice == 4) {
                break;
            }

            switch (choice) {
                case 1:
                    System.out.println(" -- Margherita pizza --");
                    System.out.print("Enter size (small, medium, large): ");
                    String size = scanner.next();
                    Pizza.validateSize(size);
                    System.out.print("Enter quantity: ");
                    int quantity = scanner.nextInt();
                    Pizza margherita = new Pizza("Margherita", Pizza.MARGHERITA_BASEPRICE, quantity, size);
                    items[n++] = margherita;
                    break;
                case 2:
                    System.out.println(" -- Pepperoni pizza --");
                    System.out.print("Enter size (small, medium, large): ");
                    String size2 = scanner.next();
                    Pizza.validateSize(size2);
                    System.out.print("Enter quantity: ");
                    int quantity1 = scanner.nextInt();
                    Pizza pepperoni = new Pizza("Pepperoni", Pizza.PEPPERONI_BASEPRICE, quantity1, size2);
                    items[n++] = pepperoni;
                    break;
                case 3:
                    System.out.println(" -- Veggie pizza --");
                    System.out.print("Enter size (small, medium, large): ");
                    String size3 = scanner.next();
                    Pizza.validateSize(size3);
                    System.out.print("Enter quantity: ");
                    int quantity2 = scanner.nextInt();
                    Pizza veggie = new Pizza("Veggie", Pizza.VEGGIE_BASEPRICE, quantity2, size3);
                    items[n++] = veggie;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }

        }

        return n;
    }

    private static int handleBurgerSelection(Scanner scanner, Items[] items, int n) {
        while (true) {
            System.out.println("Burger Menu:");
            System.out.println("1. Classic Beef Burgers ");
            System.out.println("2. Poultry & Seafood Burgers ");
            System.out.println("3. Vegetarian & Plant-Based Burgers");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            if (choice == 4) {
                break;
            }

            switch (choice) {
                case 1:
                    System.out.println(" -- Classic Beef Burger --");
                    System.out.print("Enter quantity: ");
                    int quantity = scanner.nextInt();
                    Burger normal = new Burger("Classic Beef", Burger.CLASSIC_BEEF_PRICE, quantity, "classic");
                    items[n++] = normal;
                    break;
                case 2:
                    System.out.println(" -- Poultry & Seafood Burger --");
                    System.out.print("Enter quantity: ");
                    int quantity2 = scanner.nextInt();
                    Burger poultry = new Burger("Poultry & Seafood", Burger.Poultry_SEAFOOD_PRICE, quantity2, "poultry");
                    items[n++] = poultry;
                    break;
                case 3:
                    System.out.println(" -- Vegetarian & Plant-Based Burger --");
                    System.out.print("Enter quantity: ");
                    int quantity3 = scanner.nextInt();
                    Burger vegetarian = new Burger("Vegetarian & Plant-Based", Burger.VEGETARIAN_PLANT_BASED_PRICE, quantity3, "vegetarian");
                    items[n++] = vegetarian;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }

        }

        return n;
    }

    private static int handleDrinkSelection(Scanner scanner, Items[] items, int n) {

        while (true) {
            System.out.println("Drink Menu:");
            System.out.println("1. Coke ");
            System.out.println("2. Pepsi ");
            System.out.println("3. Sprite");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            if (choice == 4) {
                break;
            }

            switch (choice) {
                case 1:
                    System.out.println(" -- Coke --");
                    System.out.print("Enter size (1.0 L, 1.5 L for medium, 2.0 L for large): ");
                    double size = scanner.nextDouble();
                    Drink.validateSize(size);
                    System.out.print("Enter quantity: ");
                    int quantity = scanner.nextInt();
                    Drink coke = new Drink("Coke", Drink.COKE_PRICE, quantity, size);
                    items[n++] = coke;
                    break;
                case 2:
                    System.out.println(" -- Pepsi --");
                    System.out.print("Enter quantity: ");
                    int quantity2 = scanner.nextInt();
                    System.out.print("Enter size (1.0 L, 1.5 L for medium, 2.0 L for large): ");
                    double size2 = scanner.nextDouble();
                    Drink.validateSize(size2);
                    Drink pepsi = new Drink("Pepsi", Drink.PEPSI_PRICE, quantity2, size2);
                    items[n++] = pepsi;
                    break;
                case 3:
                    System.out.println(" -- Sprite --");
                    System.out.print("Enter quantity: ");
                    int quantity3 = scanner.nextInt();
                    System.out.print("Enter size (1.0 L, 1.5 L for medium, 2.0 L for large): ");
                    double size3 = scanner.nextDouble();
                    Drink.validateSize(size3);
                    Drink sprite = new Drink("Sprite", Drink.SPRITE_PRICE, quantity3, size3);
                    items[n++] = sprite;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }

        }

        return n;
    }

    private static void handlePayment(Scanner scanner, Items[] items, int n, Bill bill, Bank bank) {
        double totalAmount = bill.getTotalAmount();
        String customerId = bill.getCustomerId();

        Customer customer = bank.getCustomerById(customerId);
        if (customer == null) {
            System.out.println("Customer not found.");
            return;
        }

        System.out.println("Payment Process");
        System.out.println("------------------------");
        System.out.println("Welcome, " + customer.getName() + "!");
        System.out.print("Enter your 4-digit PIN: ");
        int pin = scanner.nextInt();
        
        customer.getDetails(pin);

        System.out.println("Total Payable Amount: $" + totalAmount);
        customer.payment(totalAmount, pin);
        System.out.println("Returning to the main menu...");

    }
}
