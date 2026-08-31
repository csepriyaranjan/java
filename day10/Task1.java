import java.util.Scanner;
class Task1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Name : ");
        String name = sc.nextLine();
        System.out.println("Enter Phone Number : ");
        String phoneNUmber = sc.nextLine();
        System.out.println("Enter email : ");
        String email = sc.next(); 
        System.out.println("Enter percentage :");
        float perc = sc.nextFloat();
        sc.nextLine(); // Consume the newline character left by nextFloat()
        System.out.println("Enter College Name : ");
        String clg = sc.nextLine(); 
        
        System.out.println("Student Details : \n Name : " + name + " Phone Number : "
        + phoneNUmber + " Email : " + email + " Percentage : "+perc
        + " College : " + clg
        );


        // Scanner sc1 = new Scanner(System.in);
        // int age = sc1.nextInt();
        // sc1.nextLine(); // Consume the newline character left by nextInt()
        // String name = sc1.nextLine();
        // System.out.println("Name : " + name + " Age : " + age);
    }
}