
    import java.util.*;
public class getline {
    public static void getline(String s){
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='\\'){
                break;
            }
            else{
                System.out.print(s.charAt(i));
            }

        }
    }
    public static void main(String args[]){

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        getline(s);
    }
    
}
