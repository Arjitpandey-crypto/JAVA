// codeforces Round 367 (Div.2)
    import java.util.*;
public class intresting_drink {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for(int i =0; i<n; i++){
            a[i] = sc.nextInt();

        }
          Arrays.sort(a);
          int q = sc.nextInt();
          for(int i=0; i<q; i++){
            int x = sc.nextInt();
            int low = 0;
            int high = a.length;
            while(low<high){
                int mid = low +(high-low)/2;
                if(a[mid]>x){
                    high = mid;
                }
                else{
                    low = mid+1;
                }
            }
            int upperbound = low;
            System.out.println(upperbound);
          }
    }
}


