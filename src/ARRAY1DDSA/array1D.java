package ARRAY1DDSA;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;
import java.util.Scanner;

//public class array1D {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Please Enter a Size Of Array: ");
//        int num = input.nextInt();
//
//        int[] arr = new int[num];
//        for (int i = 0; i < num; i++) {
//            arr[i] = input.nextInt();
//        }
//        System.out.println("The Array is: ");
//        for (int i = 0; i <num ; i++) {
//            System.out.println(arr[i] + "  ");

//        }
//
//    }
//}

public class array1D {
    public static void main(String[] args) {

        int[] arr = {91, 83, 74, 66, 15, 24, 53, 12, 91};
        for (int i = 0; i < 9; i++) {
            System.out.print(arr[i] + "  ");
        }

        Scanner input = new Scanner(System.in);
       // System.out.print("\ntotal index of Array " + arr.length );
        System.out.print("\nTotal Length of Array " +( arr.length-1));
        System.out.print("\nPrint a index you have a to want a value ot This index: ");
        int num = input.nextInt();
        if(num  <= 8) {
            System.out.println("index  " + num + " Value  is: " + arr[num]);
        }else{
            System.out.println(num + " Wrong Index Print");
        }

        boolean isFound = false;
        System.out.println("Print A Number To Check this number is already in array Yes or No");
        int num2 = input.nextInt();
        for (int i = 0; i <= arr[i];i++) {
            if (arr[i] == num2) {
                isFound = true;
                break;
            }
        }
            if (isFound) {
                System.out.println("Yes Number");
            } else {
                System.out.println("No Number");
            }

    }
}
