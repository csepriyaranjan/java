public class Customer extends Bank {
    final private String customerId;
    private String name;
    private double balance;
    private int pin;

    public Customer(String customerId, String name, double balance, int pin) {

        if (customerId == null || customerId.isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be null or empty.");
        }
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative.");
        }
        if (pin < 1000 || pin > 9999) {
            throw new IllegalArgumentException("Invalid PIN. Please enter a 4-digit PIN.");
        }
        this.customerId = customerId;
        this.name = name;
        this.balance = balance;
        this.pin = pin;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public void getDetails(int pin) {
        if (this.pin == pin) {
            System.out.println("Bank Name: " + Bank.bankName);
            System.out.println("Customer ID: " + customerId);
            System.out.println("Name: " + name);
            System.out.println("Balance: $" + balance);
        } else {
            System.out.println("Invalid PIN.");
        }
    }

    public void payment(double amount, int pin) {
        if (this.pin == pin) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Payment successful. Remaining balance: $" + balance);
                System.out.println("Thank you for your payment!");
            } else {
                System.out.println("Insufficient balance. Payment failed.");
            }
        } else {
            System.out.println("Invalid PIN.");
        }
    }
}

