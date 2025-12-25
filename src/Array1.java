import java.util.Scanner;

public class Array1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Print Array you want : ");
        int size = input.nextInt();
        int[] array = new int[size];

        System.out.println("Enter the elements of the array:");
        // int arrays = input.nextInt();
        for (int i = 0; i < size; i++) {
            System.out.print("Element " + (i + 1) + ": "); // yamdhe element1 ,element2 as next line print hot ast
          array[i] = input.nextInt();
        }
        System.out.println("The array is:");
        for (int i = 0; i < size; i++) {
            System.out.print(array[i] + " ");
        }
        input.close();
    }
}
