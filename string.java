
    import java.util.*;
public class string {
    public static void string(String A, String B){
        System.out.println(A.length()+ " " + B.length());
        System.out.println(A + B);
        String newA = B.charAt(0) + A.substring(1);
        String newB = A.charAt(0) + B.substring(1);
        System.out.println(newA + " " + newB );
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String A = sc.next();
        String B = sc.next();
        string(A,B);
    }
}


