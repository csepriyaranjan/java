public class Task1 {
    static boolean checkAge(Student obj){
        if (obj.age < 18){
            return false;
        }
        return true;
    }

    static Product checkPrice(Product product1,Product product2){
        if(product1.price > product2.price)
            return product1;
        else 
            return product2;
    }

    static Employee checkSalary(Employee emp1,Employee emp2){
        if(emp1.sal < emp2.sal)
            return emp1;
        else 
            return emp2;
    }

    static boolean checkId(Employee obj,int userId){
        if (obj.id == userId)
            return true;
        return false;
    }

    public static void main(String[] args) {
        Student student = new Student("Ram",14);
        System.out.println("  Age is greater then 18 : " + checkAge(student));
        
        Product p1 = new Product("Book", 1002, 100, null);
        Product p2 = new Product("Pen", 1003, 10, null);

        Product higherPriceProduct = checkPrice(p1, p2);
        System.out.println("\n Product Details with Higher Price :  \n Name : " + higherPriceProduct.name + 
        " Product ID : " + higherPriceProduct.pid + " Price : " + higherPriceProduct.price + " Product Type : " 
        + higherPriceProduct.ptype);


        Employee emp1 = new Employee(1001, "Ram", 10000);
        Employee emp2 = new Employee(1002, "Shyam", 20000);

        Employee lowerSalaryEmployee = checkSalary(emp1, emp2);
        System.out.println("\n Employee Details with Lower Salary :  \n ID : " + lowerSalaryEmployee.id + " Name : " 
        + lowerSalaryEmployee.name + " Salary : " + lowerSalaryEmployee.sal);     


        Employee emp3 = new Employee(101, "Mohan", 120000);
        int userId = 102;

        System.out.println(" \n Same id or not : " + checkId(emp3, userId));


    }
}


//final reference variable

// public class Task1{
//     public static void main(String[] args) {
//         Employee emp1 = new Employee(1001, "Ram", 10000);
//         emp1= new Employee(1002, "Shyam", 20000);
        
//         System.out.println("Employee Details with Lower Salary :  \n ID : " + emp1.id + " Name : " + emp1.name + " Salary : " + emp1.sal);  

//     }
// }