public class Controller {
    public static void main(String[] args) {
        // Student s1 = new Student();
        Student s2 = new Student("Alice", 85, 90, 78, 88, 92);

        // System.out.println("Total marks of " + s1.name + ": " + s1.totalMarks());
        System.out.println("Total marks of " + s2.name + ": " + s2.totalMarks() + " Percentage: " + (s2.totalMarks() / 5.0) + "%");

        System.out.println("Is " + s2.name + " passed? " + (s2.isPassed() ? "Yes" : "No")); 


        Circle circle = new Circle(5);
        System.out.println("Area of Circle : " + circle.calculateArea());   
        System.out.println("Circumference of Circle : " + circle.calculateCircumference());

        ElectricityBill bill = new ElectricityBill(150);
        System.out.println("Electricity Bill: " + bill.calculateBill());

    }   
}
 