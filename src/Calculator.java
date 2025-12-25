//import java.util.Scanner;
//
//public class Calculator {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Enter a first number: ");
//        int first = input.nextInt();
//        System.out.println("Enter a second Number: ");
//        int second = input.nextInt();
//        System.out.println("Now ,Enter the operation (+ ,-,*,/): ");
//        String operation = input.next(); // user kadun string madhli value ghenyasthi
//        int result;
//
//
//        switch (operation ){
//            case "+" ->result = first + second; // He lai carefully lihav lagt
//            case "-" ->result = first - second;
//            case "*" ->result = first * second;
//            case "/" ->{
//            if (second == 0){
//                System.out.println("Invalid numbefr");
//                return;
//            }
//                result = first / second;
//            }
//            default -> {
//                System.out.println("Error: Invalid operation.");
//                return;
//            }
//        }
//
//        System.out.println("Your answer is: " + result);
//    }
//}


import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to calculator");
        System.out.println("Print first number:");
        double first = input.nextInt();
        System.out.println("Print second number:");
        double second = input.nextInt();
        System.out.println("Enter the Operands:(+ , - , *, /)");
        String operation = input.next();
        double result;

        switch (operation) {
            case "+" -> result = first + second;
            case "-" -> result = first - second;
            case "*" -> result = first * second;
            case "/" -> {
                if (second == 0) {
                    System.out.println("Invalid number");
                    return;
                }
                result = first / second;

            }
            default -> {
                System.out.println("Error: Invalid operation.");
                return;
            }

            }
            System.out.println("Your final Ans is" + result);

        }


    }



























