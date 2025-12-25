import java.util.Scanner;

public class Star {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Print any number:");
        int num = input.nextInt();

        for (int i = 0; i < num ; i++){
            for (int j = 0 ; j< i; j++){
                System.out.printf(" * ");
            }
            System.out.println();
        }
    }
}

