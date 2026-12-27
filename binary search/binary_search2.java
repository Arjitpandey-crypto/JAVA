import java.util.*;
public class binary_search2 {
    public static int binarysearch(int numbers[], int key){
     int start = 0;
     int end = numbers.length-1;
     while(start<=end){
        int mid = (start + end)/2;
        //comparision
        if(numbers[mid]==key){
            return mid;
        }
        if(numbers[mid]<key){
            start = mid+1;
        }
        else{
            end = mid-1;
        }
     }
     return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numbers[] = {2,4,6,8,10,12,14};
        int key = 8;
        System.out.println("index of key is:" + binarysearch(numbers,key));
    }

}
