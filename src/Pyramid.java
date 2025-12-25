import java.util.Scanner;

public class Pyramid {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Print A number want to print pyramid:");
        int num = input.nextInt();

        for (int i = 0; i < num; i++) {
            // Print spaces
            for (int j = 0; j < num - i - 1; j++) {
                System.out.print(" "); // 3 spaces for alignment
            }
            // Print stars
            for (int k = 0; k <= i; k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
