/**
 * Employee
 */
public class Employee {

    String name;
    int id;
    long phone;

    void setData(String name,int id,long phone){
        this.name = name;
        this.id  = id ;
        this.phone = phone;
    }
   void printData(){
        System.out.println(name +" "+id+" "+phone);
    }
}