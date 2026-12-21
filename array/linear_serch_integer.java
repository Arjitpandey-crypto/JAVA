
 import java.util.*;
public class linear_serch_integer {
    

    public static int linearsearch(int numbers[],int key){
       for(int i = 0; i<numbers.length; i++){
        if(numbers[i] == key){
            return i;
        }
       } 
       return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numbers [] = {2,4,6,8,10,12,16};
        int key = 10;
        int index = linearsearch(numbers,key);
        if(index == -1){
            System.out.println("NOT FOUND!");
        }else{
            System.out.println("key is at index:" + index);
        }
    }
}

