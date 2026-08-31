import java.util.Scanner;

public class Task2 {

    //Q2
    static boolean isVowel(String name){
        char fChar = name.toLowerCase().charAt(0) ;
        if (fChar == 'a' || fChar == 'e' || fChar == 'i' || fChar == 'o' || fChar == 'u' ){
            return true;
        }
        return false;
    }


    //Q3
    static boolean isSumGreaterThen100(int n1,int n2,int n3){
        return n1+n2+n3 >= 100;
    }

    //Q4
    static int firstCharAscii(String name){
        return name.charAt(0);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //Q2

        System.out.println("Enter Name : ");
        String name = sc.nextLine();
        System.out.println("First Char is Vowel ? : " + isVowel(name));

        //Q3

        System.out.println("Enter 3 numbers : ");
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int n3 = sc.nextInt();
        System.out.println("Is sum Greater then 100 : "+isSumGreaterThen100(n1, n2, n3));

        //Q4

        System.out.println("Enter Name : ");
        String n = sc.nextLine();
        System.out.println("ASCII of First Char : " + firstCharAscii(n));


    }
}
