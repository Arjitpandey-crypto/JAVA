
    import java.util.*;
public class count {
    public static void count(String s ){
        int sum = 0;
        for(int i =0; i<s.length(); i++){
            int digit = s.charAt(i) - '0';
            sum = sum + digit;
    
        }
        System.out.println(sum);
    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        count(s);
    }
}

