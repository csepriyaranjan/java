public class Bank {
    public static final String bankName = "MyBank";
    public static final String bankAddress = "123 Main Street, City, Country";
    private BankCustomer[] customers;

    public Bank() {
        this.customers = new BankCustomer[10]; 
    }

    public void addCustomer(BankCustomer customer) {
        for (int i = 0; i < customers.length; i++) {
            if (customers[i] == null) {
                customers[i] = customer;
                return;
            }
        }
        System.out.println("Bank is full. Cannot add more customers.");
    }

    public BankCustomer getCustomerById(String customerId) {
        for (BankCustomer customer : customers) {
            if (customer != null && customer.getCustomerId().equalsIgnoreCase(customerId)) {
                return customer;
            }
        }
        return null; 
    }
}
