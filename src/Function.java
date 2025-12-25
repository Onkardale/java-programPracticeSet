import java.util.Scanner;

public class Function {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Enter Your Name: ");
      String str= input.next();
        greet();
        mreet();
    }

    public static void greet(){
        System.out.println("Hello");
    }
    public static void mreet(){
int a = 5;
        int b = 6;
        System.out.println(a+b);

    }
}

