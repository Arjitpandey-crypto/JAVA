
    import java.util.*;
public class compare {
    public static void compare(String x, String y){
       if(x.compareTo(y) <= 0){
        System.out.println(x);
       }
       else{
        System.out.println(y);
       }
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        String x = sc.next();
        String y = sc.next();
        compare(x,y);
    }
}


