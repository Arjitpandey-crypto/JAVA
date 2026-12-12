
    import java.util.*;

public class good_bad {

    public static void good(String s) {
        if (s.contains("010") || s.contains("101")) {
            System.out.println("Good");
        } else {
            System.out.println("Bad");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int T = sc.nextInt();

        while (T-- > 0) {
            String s = sc.next();
            good(s);
        }
    }
}


