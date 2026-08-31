public class BankCustomer {
    String name;
    int id; 
    long phone;

    public BankCustomer(String name,int id,long phone){
        this.name = name;
        this.id= id;
        this.phone = phone;
        System.out.println(" Customer Initialized. ");
    }

    public void displayData(){
        System.out.println(" Name : " + name + " ID : " + id + " Phone : " + phone);
    }
}
