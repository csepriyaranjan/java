public class Task {

    static boolean isConsonant(Employee emp) {

        char firstChar = emp.name.toLowerCase().charAt(0);   
        char lastChar = emp.name.toLowerCase().charAt(emp.name.length() - 1);
        if ((firstChar == 'a' || firstChar == 'e' || firstChar == 'i' || firstChar == 'o' || firstChar == 'u' ) ||
                (lastChar == 'a' || lastChar == 'e' || lastChar == 'i' || lastChar == 'o' || lastChar == 'u')) {
            return false;
        } else {
            return true;
        }
    }
    public static void main(String[] args) {
        Employee emp1 = new Employee(1, "kAohna", 50000);

        System.out.println("Is the first and last character of the name consonant? " + isConsonant(emp1));
    }
}
