//binary serach implementation
import java.util.*;
public class binary_search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {5, 2, 4, 6, 1, 3};
        int x = 6;
        //sorting arary
        Arrays.sort(arr);
        int low = 0;
        int high = arr.length - 1;
        boolean ans = false;
        while(low <= high){
            int mid = low+(high-low)/2;
            if(arr[mid] == x){
                ans = true;
                break;
            }
            else if(arr[mid] < x){
                low = mid+1;
            }else if(arr[mid] > x){
               high = mid-1;
            }
        }
        System.out.println(ans);
    }
}


