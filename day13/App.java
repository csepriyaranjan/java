import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the App");

        while (true) {

            System.out.println("\n1. Circle App");
            System.out.println("2. Square App");
            System.out.println("3. Rectangle App");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();

            switch (choice) {

                case 1:
                    CircleApp circleApp = new CircleApp();
                    circleApp.Menu();
                    break;

                case 2:
                    SquareApp squareApp = new SquareApp();
                    squareApp.Menu();
                    break;

                case 3:
                    RectangleApp rectangleApp = new RectangleApp();
                    rectangleApp.Menu();
                    break;

                case 4:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}