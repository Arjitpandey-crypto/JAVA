
    import java.util.*;
public class new_string {
    public static void string(String s, String t){
        System.out.println(s.length()+ " " + t.length());
        System.out.println(s + " " + t);   
    }
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        String s = sc.next();
        String t = sc.next();
        string(s, t);

    }
}

