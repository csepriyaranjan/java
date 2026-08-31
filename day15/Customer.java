public class Customer {
    final public static String bankName = "SBI";
    
    private static int accnoCounter = 100;
    private  int accno ;
    private String name;
    private double balance;
    private long phoneNumber;

    private int pin;

    public Customer(){
        this.accno = ++accnoCounter;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setPhoneNumber(long phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setPin(int pin) {
        if (pin < 9999)
            this.pin = pin;
        else 
            System.out.println("set only 4 digit pin. ");
    
    }

    public void displayCustomerDetails() {
        System.out.println("Account Number: " + this.accno);
        System.out.println("Name: " + this.name);
        System.out.println("Balance: " + this.balance);
        System.out.println("Phone Number: " + this.phoneNumber);
    }

    // core business logic 
    public void deposit(double amount ,int accno, int pin){
        if(this.accno == accno && this.pin == pin){
            this.balance += amount;
            System.out.println("Amount deposited successfully. New balance: " + this.balance);
        }else{
            System.out.println("Incorrect Credentials");
        }
    }

    public void withdraw(double amount, int accno,int pin){
        if(this.accno == accno && this.pin == pin){
            if(this.balance >= amount){
            this.balance -= amount;
            System.out.println("Amount withdrawn successfully. New balance: " + this.balance);
            }else{
                System.out.println("Insufficient balance");
            }
        }else{
            System.out.println("Incorrect Credentials");
        }
    }

    public double getBalance( int accno,int pin){
        if(this.accno == accno && this.pin == pin){
            return this.balance;
        }
        System.out.println("Incorrect Credentials");
        return 0.0;
    }

    public void changePin(int accno,int oldPin, int newPin){
        if(this.accno == accno && this.pin == oldPin){
            this.pin = newPin;
            System.out.println("PIN changed successfully");
        }else{
            System.out.println("Incorrect Credentials");
        }
    }

}
