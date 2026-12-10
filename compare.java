
    import java.util.*;
public class compare {
    public static void compare(string x, string y){
       if(x.compareTo(y) <= 0){
        System.out.println(x);
       }
       else{
        System.out.println(y);
       }
    }
    public static void main(string args[]){
        Scanner sc = new Scanner(System.in);
        string x = sc.next();
        string y = sc.next();
        compare(x,y);
    }
}


