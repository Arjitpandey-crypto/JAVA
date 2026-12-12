
   import java.util.*;
public class conversion {
    public static void conversion(String s){
        for( int i=0; i < s.length(); i++){
        char ch = s.charAt(i);
        if(ch == ','){
            System.out.print(" ");
        }
        else if(Character.isLowerCase(ch)){
            System.out.print(Character.toUpperCase(ch));
        }
        else if(Character.isUpperCase(ch)){
        System.out.print(Character.toLowerCase(ch));

    }}}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        conversion(s);
    }
}
 
