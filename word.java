public class word {
 import java.util.*;
public class words {
    public static void word(String s){
        if (s.length() > 10){
        System.out.print(s.charAt(0));
        System.out.print(s.length() - 2);
        System.out.println(s.charAt(s.length() - 1));
        }
        else{
           System.out.println(s);
        }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        for(int i = 0; i<T; i++){
            String s = sc.next();
            word(s);
        }
    }
}
   
}
