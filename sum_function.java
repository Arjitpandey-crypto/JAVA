
import java.util.*;
public class sum_function {
    public static void main(string args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Input an integer:");
        int digit = sc.nextInt();
        System.out.println("the sum is " + sumdigits(digit));
    }
    public static int sumdigits(int n){
        int sumofdigits = 0;
       while(n > 0){
        int lastdigit = n % 10;
        sumofdigits += lastdigit;
        n /= 10;
       }
       return sumofdigits;
    }
}
