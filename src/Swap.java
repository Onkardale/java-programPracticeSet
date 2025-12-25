import java.util.Scanner;

public class Swap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Print first number:");
        int a = input.nextInt();
        System.out.println("Print second  number:");
        int b = input.nextInt();
        System.out.println("After Swapping");
        System.out.println("a =" +a);  // 50
        System.out.println("b = " +b);  // 60

      a = a + b;
      b = a - b;
      a = a - b;

        System.out.println("Swapping done");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

    }
}
