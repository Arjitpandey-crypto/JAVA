//codeforeces sheet 1 (problem:-W)

import java.util.*;
public class mathematical {
    public static void main(string args[]){
        Scanner sc = new Scanner(System.in);
       int A = sc.nextInt();
       string S = sc.next();
       int B = sc.nextInt();
       string Q = sc.next();
       int c = sc.nextInt();


       int result  = 0;

       if (S.equals("+")){
        result = A + B;      
     }
     else if (S.equals("-")){
        result = A - B;
     }
     else if(S.equals("*")){
        result = A * B;
     }
     if (result == c){
        System.out.println("Yes");
    }
    else{
        System.out.println(result);
    }
    }
}
