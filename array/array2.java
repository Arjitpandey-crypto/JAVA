
    // store marks of 3 subject using array and how much percent he got 
import java.util.*;
public class array2{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int marks[] = new int[100];
        marks[0] = sc.nextInt(); //phy
        marks[1] = sc.nextInt(); //chem
        marks[2] = sc.nextInt(); //math

        System.out.println("phy:" + marks[0]);
        System.out.println("chem:" + marks[1]);
        System.out.println("math:" + marks[2]);
        int percentage = (marks[0] + marks[1] + marks[2])/3;
        System.out.println("percentage =" + percentage + "%");
}
}

