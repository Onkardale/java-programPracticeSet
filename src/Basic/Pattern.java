package Basic;

import java.util.Scanner;

public class Pattern {
    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("Print a Number of rows: ");
//        int num = input.nextInt()

        int num = 5;

// outer loop
        for (int i = 0; i < num; i++) {
            // inner loop
            for (int j = 0; j < num; j++) {
                if (i == num - 1 && j > 0) {
                    break;
                }
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
