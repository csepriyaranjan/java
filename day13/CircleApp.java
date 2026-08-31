import java.util.Scanner;

public class CircleApp {
    double radius;

    public double calculateArea() {
        return Math.PI * this.radius * this.radius;
    }

    public double calculateCircumference() {
        return 2 * Math.PI * this.radius;
    }

    public void details() {
        System.out.println("Radius: " + this.radius);
        System.out.println("Area: " + this.calculateArea());
        System.out.println("Circumference: " + this.calculateCircumference());
    }

    public void Menu() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to Circle App");
        while (true) {
            System.out.println("Menu:");
            System.out.println("a. Calculate Area");
            System.out.println("p. Calculate Circumference");
            System.out.println("d. Display Details");
            System.out.println("e. Exit");
            System.out.print("Enter your choice: ");

            char choice = scanner.next().charAt(0);


            if (choice == 'e') {
                System.out.println("Exiting...");
                return;
            }

            System.out.println("Enter the radius of the circle: ");
            this.radius = scanner.nextDouble();

            switch (choice) {
                case 'a':
                    System.out.println("Area: " + this.calculateArea());
                    break;
                case 'p':
                    System.out.println("Circumference: " + this.calculateCircumference());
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
