import java.util.Scanner;

public class RectangleApp {
    double length;
    double breadth;

    public double calculateArea() {
        return this.length * this.breadth;
    }

    public double calculatePerimeter() {
        return 2 * (this.length + this.breadth);
    }

    public void details() {
        System.out.println("Length: " + this.length);
        System.out.println("Breadth: " + this.breadth);
        System.out.println("Area: " + this.calculateArea());
        System.out.println("Perimeter: " + this.calculatePerimeter());
    }

    public void Menu() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Rectangle App");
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

            System.out.println("Enter the length of the rectangle: ");
            this.length = scanner.nextDouble();
            System.out.println("Enter the breadth of the rectangle: ");
            this.breadth = scanner.nextDouble();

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
