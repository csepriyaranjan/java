public class User {
    private String name;
    private String phoneNumber;
    private String userId;
    private int pin;
    private double totalAmountPaid;
    private double totalAmountDue;
    private boolean isInitialPaymentDone = false;
  

    public User(String name, String phoneNumber , String userId, int pin) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Name cannot be null or empty.");
        }
        if (phoneNumber == null || phoneNumber.isEmpty()) {
            throw new IllegalArgumentException("Phone number cannot be null or empty.");
        }
        if (userId == null || userId.isEmpty()) {
            throw new IllegalArgumentException("User ID cannot be null or empty.");
        }
        if (pin < 1000 || pin > 9999) {
            throw new IllegalArgumentException("Invalid PIN. Please enter a 4-digit PIN.");
        }
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.userId = userId;
        this.pin = pin;
        this.totalAmountPaid = 0.0;
        this.totalAmountDue = 0.0;
    }
    public void addTotalAmountDue(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Due amount must be greater than zero.");
        }
        totalAmountDue += amount;
    }
    public boolean isInitialPaymentDone() {
        return isInitialPaymentDone;
    }
    public void setInitialPaymentDone(boolean initialPaymentDone) {
        isInitialPaymentDone = initialPaymentDone;
    }
    public String getUserId() {
        return userId;
    }
    public String getName() {
        return name;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void getDetails(String userId, int pin) {
        if (this.userId == null || !this.userId.equalsIgnoreCase(userId)) {
            System.out.println("Invalid User ID.");
            return;
        }
        if (this.pin != pin) {
            System.out.println("Invalid PIN.");
            return;
        }
        System.out.println("Customer Name: " + name);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Total Amount Paid: $" + totalAmountPaid);
        System.out.println("Total Amount Due: $" + totalAmountDue);
    }

    public void addPayment(String userId, int pin, double amount,BankCustomer bankCustomer,int bankPin) {
        if (this.userId == null || !this.userId.equalsIgnoreCase(userId)) {
            throw new IllegalArgumentException("Invalid User ID.");
        }
        if (this.pin != pin) {
            throw new IllegalArgumentException("Invalid PIN.");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero.");
        }
        if(totalAmountDue <= 0) {
            throw new IllegalArgumentException("You have no outstanding dues.");
        }

        String paymentResult = bankCustomer.payment(bankCustomer.getCustomerId(), bankPin, amount);
        if (paymentResult.equals("success")) {

            if (!isInitialPaymentDone) {
                isInitialPaymentDone = true;
            }
            if (totalAmountDue < amount) {
                throw new IllegalArgumentException("Payment amount exceeds total amount due.");
            }
            totalAmountPaid += amount;
            totalAmountDue -= amount;
            System.out.println("Payment of $" + amount + " has been made successfully."+
                    " Total Amount Paid: $" + totalAmountPaid + ", Total Amount Due: $" + totalAmountDue);
        } else {
            throw new IllegalArgumentException("Payment failed.");
        }
    }

    public double getTotalAmountPaid() {
        
        return totalAmountPaid;
    }
    public double getTotalAmountDue() {
        
        return totalAmountDue;
    }
   
}
