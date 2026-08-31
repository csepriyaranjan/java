import java.util.Scanner;

public class Controller {
    public static void main(String[] args) {

        while(true){
            System.out.println("1. Draw Circle");
            System.out.println("2. Draw Rectangle");
            System.out.println("3. Draw Square");
            System.out.println("4. Exit");

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch(choice){
                case 1:
                    System.out.print("Enter radius of circle: ");
                    double radius = sc.nextDouble();
                    Circle c = new Circle(radius);
                    c.draw();
                    System.out.println("Area of circle is: " + c.area());
                    break;
                case 2:
                    System.out.print("Enter length of rectangle: ");
                    double length = sc.nextDouble();
                    System.out.print("Enter breadth of rectangle: ");
                    double breadth = sc.nextDouble();
                    Rectangle r = new Rectangle(length, breadth);
                    r.draw();
                    System.out.println("Area of rectangle is: " + r.area());
                    break;
                case 3:
                    System.out.print("Enter side of square: ");
                    double side = sc.nextDouble();
                    Square s = new Square(side);
                    s.draw();
                    System.out.println("Area of square is: " + s.area());
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
        
    }
}
