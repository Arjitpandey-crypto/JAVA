 // search in a string array your fav item is in which index

import java.util.*;
public class linear_serch_string {
    public static int serch(String menu[], String fav){
       for(int i=0; i < menu.length; i++){
        if(menu[i].equals(fav)){
          return i;
        }
       }
       return -1;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String menu [] = {"dosha", "tiiki", "chhat", "samosa", "coke", "frooti"};
        String fav = "chhat";
        int index = serch(menu,fav);
        if(index == -1){
            System.out.println("NOT FOUND!");
        }else{
            System.out.println("key is at index:" + index);
        }
    }
}


