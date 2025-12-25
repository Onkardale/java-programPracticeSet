package ExceptionHandling;
//
//public class Exception1 {
//    public static void main(String[] args) {
////        int[] arr = new int[2];
////
////        System.out.println(arr[5]);
//        try {
//            int num = 60 / 0;
//            System.out.println(num);
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//
//        }
//
//    }
//}
//public class Exception1 {
//    public static void main(String[] args) {
//        try {
//            int num = 60 / 5;
//            System.out.println(num);
//        } catch (ArithmeticException e) {
//            System.out.println("Error: Division by zero is not allowed!");
//        }
//
//        System.out.println("Program continues normally...");
//    }
//}
//public class Exception1 {
//    public static void main(String[] args) {
//        int[] a = new int[5];
//        a[3] = 46;
//
//        System.out.println("Hello Guys");
//
//        try {
//            System.out.println(a[8]);
//            int result = 5/0;
//            System.out.println(result);
//        }catch (ArrayIndexOutOfBoundsException q){
//            System.out.println("Tried to access the out of bound element: ");
//        }try {
//            int result = 5/0;
//            System.out.println(result);
//        }catch(ArithmeticException e){
//            System.out.println("Numbers Nit tak yedya");
//        }
//
//
//    }
//}

//public class Exception1 {
//    public static void main(String[] args) {
//        int[] a = new int[5];
//
////        try{
////            System.out.println(a[8]);
////            int result = 5/0;
////        }catch(ArrayIndexOutOfBoundsException | ArithmeticException e){
////            System.out.println("Handle Multiple exception On time ");
////
////        }
//        try{
//            int result = 5/0;
//            System.out.println(a[8]);
//        } catch (Exception e) { // he exception konte pan error handle kart
//            System.out.println("OK");
//        }
//    }
//}

//public class Exception1 {
//    public static void main(String[] args) {
//        int num = 121;
//        int ori = num;
//        int rev = 0;
//
//        for(; num != 0; num = num /10){
//            int rem = num % 10;
//            rev = rev * 10 + rem;
//        }
//        if (ori == rev){
//            System.out.println("Palindrome");
//        }else{
//            System.out.println("Not Palindrome ");
//        }
//    }
//}
//public class Exception1 {
//    public static void main(String[] args) {
//        int num = 1538;
//        int original = num;
//        int alladd = 0;
//        for (; num != 0; num = num / 10) {
//        int rem = num % 10;
//        int temp = rem * rem * rem;
//        alladd += temp;
//
//    }
//       if (original == alladd){
//           System.out.println("Armstrong ");
//       }else{
//           System.out.println("Not Armstrong");
//       }
//}
//}
//public class Exception1 {
//    public static void main(String[] args) {
//        int num = 5;
//        int temp = 1;
//
//        for (int i = 1; i <= num; i++) {
//            temp *= i;
//        }
//        System.out.println(temp);
//    }
//}
//public  class Exception1 {
//    public static void main(String[] args) {
//        String s1 = "hello";
//        String s2 = "";
//        int vowels = 0;
//        int consonents  = 0;
//
//
//
//
//
//        for (int i = 0; i < s1.length(); i++) {
//            char ch = s1.charAt(i);
//
//
//       if (ch == 'a' || ch == 'e') {
//           vowels++;
//       }else {
//           consonents++;
//       }
//        }
//        System.out.println(vowels);
//        System.out.println(consonents);
//    }
//}
//public class Exception1 {
//    public static void main(String[] args) {
//        String s1 = "okO";
//        String s2 = "";
//        s1 = s1.toLowerCase();
//        for (int i = s1.length() -1; i >= 0 ; i--) {
//            char ch = s1.charAt(i);
//            s2 += ch;
//
//        }
//        System.out.println(s2);
//        System.out.println(s1);
//        if (s1.equals(s2)){
//            System.out.println("Palindrome String");
//        }else{
//            System.out.println("Not Palindrome ");
//        }
//
//
//        System.out.println(new StringBuilder(s1) .reverse());
//    }
//}

//public class Exception1 {
//    public static void main(String[] args) {
//        int[] arr = {1,2,3,4,5,6,7,8,9,10};
//        for (int i = arr.length-1; i >= 0 ; i--) {
//            System.out.println(arr[i]);
//        }
//    }
//}
//public class Exception1 {
//    public static void main(String[] args) {
//         String s1 = "MAdam"; v
//         s1 = s1.toLowerCase();
//         String s2 = "";
//
//          s2 = String.valueOf(new StringBuilder(s1).reverse());
//
//          if (s1.equals(s2)){
//              System.out.println("String is Palindrome");
//          }else{
//              System.out.println("String is not Palindrome ");
//          }
//    }
////}
//public class Exception1 {
//    public static void main(String[] args) {
//        int num = 5;
//        for (int i = 1; i <=  num; i++) {
//            for (int j = 1; j <= num - i; j++) {
//                System.out.print(" ");
//            }
//            for (int j = 1; j <= i; j++) {
//                System.out.print(" *");
//            }
//            System.out.println();
//        }
//    }
//}

//public
//class Exception1 {
//    public static void main(String[] args) {
//        int count = 0;
//        for (int i = 1; i <= 10 ; i++) {
//            count += i;
//        }
//        System.out.println(count);
//    }
//}
//public class Exception1 {
//    public static void main(String[] args) {
//        int temp = 0;
//
//        for (int i = ; ; i++) {
//            if (4 % i  == 0 || 6 % i == 0);
//            temp = i;
//            break;
//        }
//        System.out.println(temp);
//    }
//}









































