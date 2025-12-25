import java.util.Scanner;

public class Factorail {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("print Any number:  ");
        int num = input.nextInt();

        long fact = 1;
        for (int i = 1; i <=num ; i++) {
            fact *= i;


        }
        System.out.print("Fact  of " + num +" is "+ fact);


    }
}