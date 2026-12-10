
    import java.util.*;
public class getline {
    public static void getline(string s){
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)=='\\'){
                break;
            }
            else{
                System.out.print(s.charAt(i));
            }

        }
    }
    public static void main(string args[]){

        Scanner sc = new Scanner(System.in);
        string s = sc.nextLine();
        getline(s);
    }
    
}
