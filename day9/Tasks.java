class Tasks {
    //Q1 :
    static char firstCharacter(String s){
        return s.charAt(0);
    }
    //Q2 :
    static char lastCharacter(String s){
        return s.charAt(s.length()-1);
    }
    //Q3 : 
    static boolean evenLength(String s){
        return s.length() % 2 == 0;
    }
    //Q4 :
    static boolean checkMultiple(String s, int n){
        return n % s.length() == 0;
    }
    //Q5 : 
    static boolean checkFirstChar(String s, char c){
        return s.charAt(0) == c;
    }


    public static void main(String[] args) {
        String str = "Java";
       System.out.println(" Q1 : "+ firstCharacter(str)); 
       System.out.println(" Q2 : " + lastCharacter(str));
       System.out.println(" Q3 : " + evenLength(str));
       System.out.println(" Q4 : " + checkMultiple(str,20));
       System.out.println(" Q5 : " + checkFirstChar(str,'j'));

    }
}