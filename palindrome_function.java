
import java.util.*;
public class palindrome_function {
    public static void main(string args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number:");
        int palindrome = sc.nextInt();
        if(ispalindrome(palindrome)){
            System.out.println("Number is a palindrome:" + palindrome);
        }
        else{
            System.out.println("Number is not a palindrome:" + palindrome);
        }
    }
    public static boolean ispalindrome(int number){
        int palindrome = number;
        int rev = 0;
        while(palindrome != 0){
            int remainder = palindrome%10;
            rev = rev * 10 + remainder;
            palindrome = palindrome / 10;
        }
        return rev == number;
    }

}
