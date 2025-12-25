package Recursion;

import java.util.Scanner;

//public class Recursion1st {
//
//    public static  void name(int n){
//        if (n == 6) {
//            return;
//        }
//        System.out.println(n);
//        name(n += n);
//
//    }
//
//    public static void main(String[] args) {
//        int n = 5;
//        name(n);
//    }
//
//}

//public class Recursion1st {
//    public static void Printsum(int i, int j, int sum) {
//        if (i == j) {
//            sum += i;
//            System.out.println(sum);
//            return;
//        }
//        sum += i;
//        Printsum(i + 1, j, sum);
//    }
//
//    public static void main(String[] args) {
//        int sum = 0;
//        Printsum(1, 4,sum);
//    }
//}
import java.util.Scanner;

public class Recursion1st {
    // Recursive function to find factorial
    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1; // base case
        } else {
            return n * factorial(n - 1); // recursive case
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = factorial(num);
        System.out.println("Factorial of " + num + " is: " + result);
    }
}




























