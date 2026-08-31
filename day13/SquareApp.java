import java.util.Scanner;

public class SquareApp {
    double side;

    public double calculateArea() {
        return this.side * this.side;
    }

    public double calculatePerimeter() {
        return 4 * this.side;
    }

    public void details() {
        System.out.println("Side: " + this.side);
        System.out.println("Area: " + this.calculateArea());
        System.out.println("Perimeter: " + this.calculatePerimeter());
    }

    public void Menu() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Square App");
        while (true) {
            System.out.println("Menu:");
            System.out.println("a. Calculate Area");
            System.out.println("p. Calculate Perimeter");
            System.out.println("d. Display Details");
            System.out.println("e. Exit");
            System.out.print("Enter your choice: ");

            char choice = scanner.next().charAt(0);

            if (choice == 'e') {
                System.out.println("Exiting...");
                return;
            }

            System.out.println("Enter the side of the square: ");
            this.side = scanner.nextDouble();

            switch (choice) {
                case 'a':
                    System.out.println("Area: " + this.calculateArea());
                    break;
                case 'p':
                    System.out.println("Perimeter: " + this.calculatePerimeter());
                    break;
                case 'd':
                    this.details();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}
