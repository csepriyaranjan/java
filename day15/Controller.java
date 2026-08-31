import java.util.Scanner;

public class Controller {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Customer cr = new Customer();

        System.out.println("Welcome to the Banking System");

        System.out.println("Enter Customer details : ");
        System.out.println("Enter name : ");
        cr.setName(sc.next());
        System.out.println("Enter Phone Number : ");
        cr.setPhoneNumber(sc.nextLong());
        System.out.println("Enter PIN : ");
        cr.setPin(sc.nextInt());
        cr.displayCustomerDetails();


        System.out.println("Select an operation : \n1. Deposit \n2. Withdraw \n3. Check Balance \n4. Change PIN \n5. Exit");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Enter amount to deposit : ");
                double amount = sc.nextDouble();
                System.out.println("Enter Account Number : ");
                int accno = sc.nextInt();
                System.out.println("Enter PIN : ");
                int pin = sc.nextInt();
                cr.deposit(amount, accno, pin);
                break;
            case 2:
                System.out.println("Enter amount to withdraw : ");
                double withdrawAmount = sc.nextDouble();
                System.out.println("Enter Account Number : ");
                int withdrawAccno = sc.nextInt();
                System.out.println("Enter PIN : ");
                int withdrawPin = sc.nextInt();
                cr.withdraw(withdrawAmount, withdrawAccno, withdrawPin);
                break;
            case 3:
                System.out.println("Enter Account Number : ");
                int balanceAccno = sc.nextInt();
                System.out.println("Enter PIN : ");
                int balancePin = sc.nextInt();
                double balance = cr.getBalance(balanceAccno, balancePin);
                if (balance != -1) {
                    System.out.println("Your balance is : " + balance);
                }
                break;
            case 4:
                System.out.println("Enter new PIN : ");
                int newPin = sc.nextInt();
                cr.setPin(newPin);
                break;
            case 5:
                System.out.println("Thank you for using the Banking System");
                break;
            default:
                System.out.println("Invalid choice");
        }

    }
}
