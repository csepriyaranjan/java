import java.util.Scanner;

public class Cal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opt = 0;
        while (0<1) {
            System.out.println("\n==========================\n ........CALCULATOR........");
            System.out.println(
                    " 1. Addition \n 2. Substraction \n 3. Multiplication \n 4. Division \n 5. Remainder \n 6. MAX \n 7. MIN \n 8. Power \n 9. Get PI value \n 10. EXIT");
            System.out.println("Enter Option to perform any Task : ");
            opt = sc.nextInt();
            if (opt >=10) {
                return;
            }
            if(opt == 9){
                System.out.println("PI value : " + Math.PI);
                continue;
            }
            System.out.println("Enter First Number : ");
            int x = sc.nextInt();
            System.out.println("Enter Second Number : ");
            int y = sc.nextInt();

            switch (opt) {
                case 1:
                    int sum = x + y;
                    System.out.println(x + " + " + y + " : "+ sum);
                    break;
                case 2:
                    int sub = x - y;
                    System.out.println(x + " - " + y + " : " + sub);
                    break;
                case 3:
                    int mul = x * y;
                    System.out.println(x + " * " + y + " : " + mul);
                    break;
                case 4:
                    double div = x / y;
                    System.out.println(x + " / " + y + " : " + div);
                    break;
                case 5:
                    int mod = x % y;
                    System.out.println(x + " % " + y + " : " + mod);
                    break;
                case 6:
                    System.out.println("MAX " + x + " & " + y + " : " + Math.max(x, y));
                    break;
                case 7:
                    System.out.println("MIN " + x + " & " + y + " : " + Math.min(x, y));
                    break;
                case 8:
                    System.out.println("POWER " + x + " & " + y + " : " + Math.pow(x, y));
                    break;
            }

        }
    }
}
