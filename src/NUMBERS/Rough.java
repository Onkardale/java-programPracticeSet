package NUMBERS;
//import java.util.Enumeration;
//import java.util.Scanner;
//
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//
//        int greatest= Integer.MIN_VALUE;
//        System.out.println("Enter A 5 Number: ");
//
//        for (int i = 1; i <= 5; i++) {
//            int num = input.nextInt();;
//            if (num > greatest){
//                greatest = num;
//
//            }
//
//        }
//
//
//
//
////        greatest = Math.min(num3, Math.min(num1,num2));
////        System.out.println(greatest + " Is That Minimum Number");
//        System.out.println("Greatest number is: " +greatest);
//    }
//}

//public class Rough {
//    public static void main(String[] args) {
//        int rem = 0;
//        int num = 987;
//        while (num != 0){
//            rem = num % 4;
//            num = num /10;
//        }
//        System.out.println(rem);
// }
// }

//public class Rough {
//    public static void main(String[] args) {
//        int a = 4;
//       int result = ++a + --a * a;
//        System.out.println(a +"  "+  result);
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        int a = 2;
//        int b = 3;
//        int c = a * b++ + --a;
//        System.out.println(a+"  "+b+"  "+"  "+c);
//    }
//}

//public class Rough {
//    public static void main(String[] args) {
//        int a = 5;
//        int b = 3;

import java.awt.desktop.SystemEventListener;
import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.sql.SQLOutput;
import java.util.*;

////        b+= a-- - --b - --b - --a * 2;
//        int c= a-- - --b - --b - --a * 2;
//        System.out.println(a + "  " + c+ "  "+b);
//        System.out.println(b);
 //   }
// }
//public class Rough {
//    public static void main(String[] args){
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Two Numbers: ");
//        int a = input.nextInt();
//        int b = input.nextInt();
//        greet(a ,b);
//        call();
//
//
//    }
//    public static void greet(int a,int b){
//        int c = a + b;
//        System.out.println("Addition of two numbers is: "+c);
//    }
//    public static  String call() {
//        String s1 = "Good Morning";
//        String s2 = "Good Afternoon";
//        System.out.println(s2);
//        return s2;
//
//    }
//
//}

//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Number: ");
//        int num = input.nextInt();
//        for (int i = 1; i <=10; i++) {
//            System.out.println(num * i);
//
//        }
//
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A NUmber: ");
//        int num = input.nextInt();
//        long fact = 1;
//        for (int i = 1; i <= num ; i++) {
//            fact *= i;
//
//        }
//        System.out.println("Factorial of  " +num+"  is "+ fact);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        double x = 0.0;
//        int y = 10;
//        System.out.println();
//
//    }
//}
 //       2D- ARRAY       //

//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int rows = input.nextInt();
//        int col = input.nextInt();
//
//        int[][] arr = new int[3][4];
//
//        //rows
//        for (int i = 0; i < rows; i++) {
//// colums
//            for (int j = 0; j < col; j++) {
//                arr [i][j] = input.nextInt();
//            }
//
//        }
//for (int i = 0; i< rows; i++){
//    for (int j = 0; j < col; j++) {
//        System.out.println(arr[i][j]+"  ");

//}
//    System.out.println( );
//}
//
//    }
//}

//public class Rough {
//    public static void main(String[] args) {
//        int[][] arr = {
//                {2,3,4,5},
//                {4,6,3,1}
//        };
//        for (int i = 0; i < 2; i++) {
//            for (int j = 0; j < 4; j++) {
//                System.out.print(arr[i][j]+" ");
//            }
//            System.out.println( );
//        }
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//int[][] arr = {
//        {24, 65, 44, 21,6,5},
//        {43, 21, 22, 45,5,6},
//        {3,  5,  7, 8, 0, 9},
//        {11, 12, 13, 15,67,0}
//};
//
//        for (int i = 0; i <4 ; i++) {
//            for (int j = 0; j <6; j++) {
//                System.out.print(arr[i][j]+"  ");
//            }
//            System.out.println();
//        }
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A NUmber: ");
//        int num = input.nextInt();
//        int rem = 0;
//
//        for (; num != 0 ;num = num / 10) {
//            rem= num % 10;
//            System.out.print(rem);
//
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("  * * * * * Welcome To Number Printer * * * * * ");
//        int greatest = Integer.MAX_VALUE;
//        for (int i = 1; i <= 3; i++) {
//            System.out.print("Print " + i + " Number: ");
//            int num = input.nextInt();
//
//
//        if (num > greatest) {
//            greatest = num;
//        }
//    }
//        System.out.println(greatest);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("How Many Numbers you find to Average:  ");
//        double Avgnum = input.nextInt();
//
//        double add = 0;
//        for (int i = 1; i <=Avgnum ; i++) {
//            System.out.println("Print "+ i +" Number: ");
//           double num = input.nextInt();
//           add += num;
//        }
//        System.out.println("Additon Of Numbers : "+ add);
//        System.out.println("Average Of These Numbers : "+add/Avgnum);
//    }
//}

//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
////        System.out.print("Print A Number: ");
////       double num = input.nextInt();
//        arm();
//
//
//    }
//
//    public static double arm() {
//        System.out.print("Print A  Number: ");
//
//        double pow = 0;
//        int  myValue = 0;
//        int component = 3;
//        Scanner input = new Scanner(System.in);
//        int num = input.nextInt();
//        int orignalnumber =num;
//
//       // System.out.println(num);
//        double rem = 0;
//        for (; num != 0; num = num / 10) {
//            rem = num % 10;
//            //System.out.println(rem + "  ");
//
//            pow=Math.pow(rem,component);
//            //System.out.println(pow);
//
//            //System.out.println("      "+Math.round(pow));
//
//
//             myValue += pow;
//        }
//        // System.out.println(orignalnumber);
//        if (orignalnumber == myValue){
//            System.out.println("Number Is Armstrong");
//        }else {
//            System.out.println("Not Armstrong");
//        }
////        System.out.println(myValue);
////        System.out.println(num);
//
//
//
//            return myValue;
//
//
//
//    }
//}


////     Palindrome Number   //
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("\nPrint A Number To Check Number Is Palindrome or Not: ");
//        int num = input.nextInt();
//
//        int orignalNumber = num;
//        int reverseNumber = 0;
//
//
//        int rem = 0;
//
//        for (; num != 0; num = num / 10) {
//            rem = num % 10;
//            reverseNumber = reverseNumber * 10 + rem;
//        }
//
//
//        if (orignalNumber == reverseNumber){
//            System.out.println("Palindrome Number");
//        }else{
//            System.out.println("Not Palindrome");
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.print("\nPrint A Numbers: ");
//        int num = input.nextInt();
//        int rem = 0;
//        int sum = 0;
//
//        for (;num != 0; num = num/10){
//            rem = num % 10;
//            sum += rem;
//        }
//        System.out.print("\nSum Of Given Numbers Is : "+sum);
//    }
//}
    // Count of Digit //
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Number: ");
//        int num = input.nextInt();
//
//
//        int orignal = num;
//        int count = 0;
//
//        if (num == 0){
//            System.out.println(count = 1);
//        }else{
//            for (; num != 0; num = num/ 10){
//                count++;
//            }
//            System.out.println("There Are "+count+"  Digits");
//        }
//
//    }
//}

//public  class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Number: ");
//        int num = input.nextInt();
//
//        boolean isPrime = true;
//
//        if (num <= 1){
//            isPrime = false;
//        }else {
//            for (int i = 2; i < num ; i++) {
//               if (num % i == 0){
//                   isPrime = false;
//               }
//            }
//        }
//        if (isPrime){
//            System.out.println("Prime Number");
//        }else{
//            System.out.println("Not Prime");
//        }
//    }
//}

//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Number To Check Number Perfect Or Not: ");
//        int num = input.nextInt();
//        int sum = 0;
//        int addition = 0;
//        int count = 0;
//        boolean isPerfect = true;
//
//        if (num <= 0){
//            isPerfect = false;
//        }else{
//            for (int i = 1; i < num; i++) {
//                sum = num % i;
//
//                if (num % i == 0){
//                    addition += i;
//                    //count++;
//                }
//
//               //  System.out.println(sum);
//
//            }
//
//        }
//        System.out.println(count);
//        System.out.println(addition);
//        System.out.println(num);
//
//        if (num == addition){
//            System.out.println("It Is Perfect number");
//        }else{
//            System.out.println("It Is Not Perfect Number");
//        }
//
//        }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print How many numbers you have: ");
//        double  num = input.nextInt();
//        double random = num;
//        double store = 0;
//
////        for (int i = 0; i < num; i++) {
////            store = num * num ;
////             random  += store -20;
////            System.out.println(random);
////        }
//
//
//        for (int i = 0; i <= num; i++) {
//            random  = Math.random();
//            System.out.println(random);
//        }
//
//    }
//}

//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Number To Number is Armstrong Or Not: ");
//        int  num = input.nextInt();
//        int  count = 0;
//        double pow = 0;
//        int  rem = 0;
//        int orignal = num;
//        int component = 3;
//
//        for (; num != 0; num  = num / 10){
//            rem = num % 10;
//            pow = Math.pow(rem,component);
//           count += pow;
//        }
//
//      if(count == orignal ){
//          System.out.println("Number Is Armstrong");
//      }else{
//          System.out.println("Number Is Not Armstrong");
//      }
//
//
//    }
//}

//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Number: ");
//        int num = input.nextInt();
//        System.out.println(0);
//
//
//        int first = 0, second = 1;
//        for (int i = 1; i <= num ; i++) {
//            int third = first + second;
//            System.out.println(third+" ");
//           first = second;
//           second = third;
//
//        }
//        System.out.println("1,2,3,4");
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int num = 5;
//        int fact = 1;
//        for (int i = 1; i <= num; i++) {
//            fact *= i;
//        }
//        System.out.println(fact);
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int gr = 0;
//        int num = 0;
//        int gratest = 0;
//        int[] arr = new int[5];
//        arr[0] = 24;
//        arr[1] = 34;
//        arr[2] = 84;
//        arr[3] = 64;
//        arr[4] = 4;
//        for (int i = 0; i < 5; i++) {
//            System.out.println(arr[i]);
//            if ( arr[i] > gratest) {
//               gratest = arr[i];
//
//
//
//            }
//
//        }
//        System.out.println("   "+gratest);
//            //gr = num + arr[i];
////            System.out.println("   "+arr[]);
//
//
//        //System.out.println(gratest);
//
//    }
//
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int a = 25;
//        int b = 45;
//        System.out.println("Value Before Swapping: "+a);
//        System.out.println("Value Before Swapping: "+b);
//
//        int c = a;
//        a = b;
//        b = c;
//
//        System.out.println("Value after swap: "+ a);
//        System.out.println(" Value after swap: " +b);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int a = 67,b=43;
//
//        System.out.println("Value before swapping a = "+a+ " b: "+b);
//        a = a + b;
//        b = a - b;
//        a = a - b;
//
//
//        System.out.println(a);
//        System.out.println(b);
//
//    }
//}
//import java.util.Scanner;
//public class Rough {
//
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Num: ");
//        int num = input.nextInt();
//        int count = 0;
//
//        for (int i = 1; i <= num ; i++) {
//            if (num  % i == 0) ;
//                count++;
//
//
//
//        }
//        System.out.println(count);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Number");
//        int num = input.nextInt();
//        int orignal = num;
//        int rem = 0;
//        double count= 0;
//        int component = 3;
//
//        for (; num != 0; num = num / 10) {
//            rem = num % 10;
//            count += Math.pow(rem, component);
//
//        }
//        if (orignal == count){
//            System.out.println("Armstrong Number");
//        }else{
//            System.out.println("Not Armstrong");
//        }
//
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A NUmber: ");
//        int num = input.nextInt();
//
//        int a = 0, b =1 ;
//        for (int i =1; i <= num; i++) {
//            int next = a + b;
//            System.out.println(next+" ");
//            a = b; //a = 1 // a=2
//            b = next; // b = 1 //
//
//
//        }
//    }
//}
// GCD
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//
//        int[] arr = new int[5];
//        int count = 0;
//        arr[0] = 12;
//        arr[1] = 16;
//        arr[2] = 13;
//        arr[3] = 56;
//        arr[4] = 70;
//        for (int i = 0; i <=4 ; i++) {
//            System.out.print(+arr[i]+" ");
//        }
//        System.out.println("\nprint a index: 0 to 4 ");
//        int num = input.nextInt();
//        for (int i = 0; i <= num; i++) ;
//            System.out.println("the element in this index "+num+" is:  "+arr[num]);
//
//
//
//        }
//
//        }
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
////        System.out.println("Print a row: ");
////        int num = input .nextInt();
//        int num = 5;
//
//        for (int i = 1; i <= num ; i++) {
//            for (int j = 1; j <= i ; j++) {
//                System.out.print(" * ");
//
//            }
//            System.out.println( );
//
//        }
//
////       System.out.println(); // just print
////        for (int i = 0; i <=num ; i++) {
////            for (int j = 1; j <= num - i ; j++) {
////                System.out.print(" * ");
////            }
////            System.out.println();
////        }
//
//        }
//
//    }

//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9};
//        int store = 0;
//        int reverse = arr.length;
//        int rem = 0;
//        int re = 0;

//        for (int i = arr.length-1; i >=0 ; i--) {
//            System.out.print("\n"+arr[i]);
         //   store = arr[i];

//            for (int j = 0; j < 8 -1; j++) {
//                System.out.println("Sorted array"+arr[i]);
//            }
//        }
//
//
//
//
//
//
////            int start = 0;
////            int end = arr.length - 1;
////
////            if (start < end) {
////
////                int temp = arr[start];
//                arr[start] = arr[end];
//                arr[end] = temp;
////
////                start++;
////                end--;
////                System.out.println("It is reverse Array: "+temp);
//////
//////            }
////            // System.out.println(rem+" nfjn");
////            // System.out.println(reverse);
////            // System.out.println(store);
////
////    }
//////}
//
//public class Rough {
//        public static void main(String[] args) {
//                int count = 0, add = 0;
//                int[] arr = {1,2,3,4,5};
//                for (int num : arr){
//                        if (num % 2 == 0){
//                                count++;
//                                //System.out.println("even Numbers: "+num);
//                        }if(num % 2 == 1){
//                                add++;
//                               // System.out.println("Odd Number: "+num);
//                        }
//
//                }
//                System.out.println(count);
//                System.out.println(add);
//        }
//}

//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Name: ");
//        String name = input.next();
//        String rem = "";
//       // System.out.println(name);
//
//        for (int i = name.length() - 1; i >= 0; i--) {
//            rem += name.charAt(i);
//        }
////        System.out.println(rem);
////        System.out.println(name);
//
//       if (name.equals(rem)){
//           System.out.println("String Is Palindrome ");
//       }else{
//           System.out.println("String Is Not Palindrome");
//       }
//    }
//}



//
//
//
//        //        System.out.println(name);
////        System.out.println(name.toLowerCase());
////        System.out.println(name.toUpperCase());
//
//    }
//}
// public class Rough {
//    public static void main(String[] args) {
//        int[] arr = {1,2,3,4,5,6};
//        int rem = 0;
//        for (int i =arr.length-1; i >=0 ; i--) {
//            rem += arr[i];
//            System.out.println("  "+rem);
//        }
//    }
//}
//
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A String: ");
//String string = input.next();
//String s11= "";
//String s1 = string;
//
//        for (int i = string.length() - 1; i >= 0 ; i--) {
//            //s11 += [i]
//
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int arr[] = {1, 4, 3, 9, 2, 7, 6, 4};
//        int rem = arr[0];  // assume first element is largest
//
//        for (int i = 1; i < arr.length; i++) {
//            if (arr[i] > rem) {
//                rem = arr[i];  // update largest
//            }
//        }
//
//        System.out.println("Largest Number in the array: " + rem);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        double[] arr ={3,4,5,7,2};
//        double count = 0;
//        for (int i = 0; i <= 4; i++) {
//            System.out.print(arr[i]+" ");
//            count +=arr[i];
//        }
//        System.out.println("\nAddition of all array elements: "+count);
//
//        System.out.println("Average of of all array elements: "+count/arr.length);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int n = 5;
//
//        for (int i = 0; i <= n ; i++) {
//            for (int j = 0; j <= i; j++) {
//                System.out.print( i );
//
//            }
//            System.out.println();
//
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        for(int i=1; i<=5; i++){
//            if(i==3) continue;
//            System.out.println(i);
//        }
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int count = 0;
//        int[] arr ={12,32,45,65,7,33};
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i]+"  ");
//            count +=arr[i];
//        }
//        System.out.println("\nAddition of Elements: "+count);
//        System.out.println("Average of Elements: "+count/ arr.length);
//    }
//}
import javax.security.sasl.SaslClient;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;

//public class Rough {
//    public static void main(String[] args) {
//        JFrame frame = new JFrame("🕒 Digital Clock");
//        frame.setSize(200, 200);
//        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        frame.getContentPane().setBackground(Color.BLACK);
//        frame.setLayout(new FlowLayout());
//
//        JLabel timeLabel = new JLabel();
//        timeLabel.setFont(new Font("Helvetica", Font.BOLD, 35));
//        timeLabel.setForeground(Color.CYAN);
//        frame.add(timeLabel);
//
//        Timer timer = new Timer(1000, e -> {
//            String time = new SimpleDateFormat("HH:mm:ss").format(new Date());
//            timeLabel.setText(time);
//        });
//
//        timer.start();
//        frame.setVisible(true);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int[] arr = new int[10];
//        int count = 0;
//        arr[0] = 21;
//        arr[1] = 19;
//        arr[2] = 24;
//        arr[3] = 45;
//        arr[4] = 32;
//        arr[5] = 29;
//        System.out.println("Array before insertion");
//        for (int i = 0; i < 6  ; i++) {
//            System.out.print(arr[i]+"  ");
//
//        }
//        System.out.println("\nEnter The element to you want to insert: ");
//        int num = input.nextInt();
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] == 0){
//                arr[i] = num;
//                System.out.println(arr[i]);
//                break;
//            }
//        }
//
//
//        System.out.print("\nArray After Insertion: ");
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i]+"New ");
//        }
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int[] arr = new int[8];
//        int count = 0;
//        arr[0] = 21;
//        arr[1] = 19;
//        arr[2] = 24;
//        arr[3] = 45;
//        arr[4] = 32;
//        arr[5] = 29;
//
//
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }
//
//
//        System.out.println("Print the element you want add: ");
//        int num = input.nextInt();
//        System.out.println("Insert A Index Number between 0 to "+arr.length+" : " );
//        int index = input.nextInt();
//        if (index >= 9){
//            System.out.println("Error");
//
//        }
//
//        for (int i = 0; i < arr.length; i++) {
//            arr[index] = num;
//                break;
//
//        }
//
//        System.out.println("New Array: ");
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//
//       }
////        // Element value Traversal
//        int traversal = 0;
//        System.out.println("print A Index Number between 0 to "+" 7"+" : " );
//        int tr = input.nextInt();
//
//        for (int i = 0; i < arr.length; i++) {
//            traversal = arr[tr];
//          }
//
//        System.out.println("Value can be store in this index  "+ tr+" is : " + traversal);
//
//        }
//    }

     //// Value traversal
//        System.out.println("Print the element to find element are store in array yes or No: ");
//        int ele = input.nextInt();
//        boolean isFound = false;
//        int el = 0;
//        for (int i = 0; i < arr.length - 1; i++) {
//            if (ele == arr[i]){
//                isFound = true;
//            }
//
//            }
//        if (isFound){
//            System.out.println("The Element is found in array");
//        }else{
//            System.out.println("The elements Is Not Found In Array");
//        }
//
//
//        }
//
//    }

//                                            //// Delete element in Array ////
//               public class Rough {
//            public static void main(String[] args) {
//                Scanner input = new Scanner(System.in);
//                int minus = 0;
//                int[] arr = {23,45,22,31,36,78,55};
//
//
//
//                System.out.println("Print The Index Number You Want to delete between 0 to 6 :");
//                int delete = input.nextInt();
//
//                for (int i = 0; i < arr.length; i++) {
//
//                }
//               // System.out.println(minus);
//
//
//                }

  //          }

//        public class Rough {
//            public static void main(String[] args) {
//                int[] arr = {23,44,56,67,45,43};
//
//                for (int i = 0; i <arr.length ; i++) {
//                    System.out.print(arr[i]+"  ");
//                }
//
//                for (int i = arr.length -1; i >= 0 ; i--) {
//                    System.out.println(arr[i]+" ");
//                }
//
//            }
//        }

//public class Rough{
//         public static void main(String[] args) {
//             int arr[] ={1,2,3,4,5,3,2,4,};
//             int count = 0;
//
//             for (int i = 0; i < arr.length; i++) {
//                 for (int j = i + 1; j < arr.length; j++) {
//                     if (arr[i] == arr[j]){
//                         System.out.println(arr[i]+" ");
//                         count ++;
//
//                     }
//
//                   //  System.out.println(arr[i]);
//                 }
//
//
//             }
//             System.out.println("Repeated Element: "+count);
//         }
////
//}
//public class Rough {
//    public static void main(String[] args) {
//        int arr[] = {1, 2, 3, 4, 5, 3, 2, 4,};
//        int count = 0;
//
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] == arr[i] + count){
//                count = arr[i];
//            }
//        }
//        System.out.println(count);;
//    }
//}
////// Permutation Program
//public class Rough {
//    public static void main(String[] args) {
//         Scanner input = new Scanner(System.in);
//         int count = 0;
//        System.out.print("Print A Number: ");
//        int num = input.nextInt();
//        for (int i = num; i <= num ; i++) {
//            if (num != num){
//                System.out.println(num);
//            }
//
//
//        }
//
//
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int[] arr = {22,15,23,12,13};
//        int count = 0;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] > count) {
//                count = arr[i];
//            }
//        }
//        System.out.println("Gratest Value Is: "+count);
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Number: ");
//        int num = input.nextInt();
//        int orignal = num;
//        int reversed = 0;
//        int rem = 0;
//
//        for (; num!=0;num = num / 10){
//            rem = num % 10;
//          reversed = reversed * 10 + rem;
//        }
//        System.out.println(reversed);
//        if (orignal == reversed){
//            System.out.println("Palindrome");
//        }else{
//            System.out.println("Not Palindrome");
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Number To Check Armstrong Or Not: ");
//        int num = input.nextInt();
//        int orignal = num;
//        double count = 0;
//        int rem = 0;
//        int com = 3;
//
//
//        for (;num !=0;num=num /10){
//            rem = num % 10;
//            count += Math.pow(rem,com);
//
//        }
//
// if (orignal == count){
//     System.out.println("Armstrong");
// }else {
//     System.out.println("Not Armstrong");
// }
//    }
//}
//// fibo
//public  class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Number To print you want: ");
//        int num = input.nextInt();;
//
//        int a = 0, b = 1;
//        System.out.println(a+" ");
//        for (int i = 0; i < num; i++) {
//            int next = a + b;
//            System.out.println(next+" ");
//            a = b;
//            b = next;
//
//
//
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print The index You Want to print A Array: ");
//        int num = input.nextInt();
//        int count = 0;
//
//        int[] arr = new  int[num];
//
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println("Print A " + i + " Value: ");
//            int num1 = input.nextInt();
//             arr[i] = num1;
//        }
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i]+" ");
//
//        }

//
//        }
//
//        }
//// Insert  element in array
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int[] arr ={12,32,43,23,12,45};
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]+"  ");
//        }
//
//
//
//        System.out.println("print the value you want to insert: ");
//        int num = input.nextInt();
//        System.out.println(num +" is element you insert in which index: 0"+" to "+ arr.length);
//        int num1 = input.nextInt();
//
//        for (int i = 0; i < arr.length; i++) {
//            arr[num1] = num;
//            System.out.println(arr[i]+" ");
//
//        }
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print  A Number: ");
//        int num = input.nextInt();
//        boolean isPrime = true;
//
//        if (num <= 1) {
//            isPrime = false;
//        } else {
//            for (int i = 2; i < num; i++) {
//                if (num % i == 0) {
//                    isPrime = false;
//
//                }
//            }
//
//        }
//        if (isPrime){
//            System.out.println("Prime Number");
//        }else{
//            System.out.println("Not Prime");
//        }
//    }
//}

//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A NUmber: ");
//        int num = input.nextInt();
//        int fact = 1;
//
//        for (int i = 1; i <= num ; i++) {
//            fact *= i;
//
//        }
//        System.out.println(fact);
//    }
//}
//public class Rough {
//    public static int factorial(int n){
//        if(n == 0|| n ==1){
//            return 1;
//        }
//        return n * factorial(n - 1);
//    }
//
//    public static void main(String[] args) {
//        int num = 5;
//        System.out.println(factorial(num));
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int[] arr = {35,12,22,14,53,21,34};
//        int count = 0;
//        int second = 0;
//        int sample = 0;
//
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] > count){
//                count = arr[i];
//            }
//
//        }
//        System.out.println("Gratest Number Is: " + count);
//        for (int i = 0; i < arr.length; i++) {
//            count = second;
//            if (arr[i] > sample || arr[i] == 53) {
//                sample = arr[i];
//                break;
//
//            }
//            }
//        System.out.println("Second Largest Number: "+sample);
//        }
//
//}
//public class Rough {
//    public static void main(String[] args) {
//        String s1 = "Hello  World";
//        String count = "";
//        String a = "a";
//        String e = "a";
//        String i = "a";
//        String o = "a";
//        String u = "a";
//        for (int j = 0; j < s1.length(); j++) {
//            char[] arr = s1.toCharArray();
//            if (s1.equals(a) && s1.equals(e) && s1.equals(i) && s1.equals(o) && s1.equals(u)){
//                System.out.println(s1);
//            }
//        }
//        System.out.println("Number of vowels: "+count);
//    }
////}
//public class Rough {
//    public static void main(String[] args) {
//        String s1 = "Hello World";
//        int count = 0; // count of vowels
//        int cou =  0; //count of  consonants
//
//        for (int j = 0; j < s1.length(); j++) {
//            char ch = Character.toLowerCase(s1.charAt(j)); // convert to lowercase
//
//            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
//                count++;
//            }else{
//                cou++;
//
//
//            }
//        }
//
//        System.out.println("Number of vowels: " + count);
//        System.out.println("Number of Consonants: "+cou);
//    }
//}

//public  class Rough {
//    public static void main(String[] args) {
//        int count = 0;
//        int co = 0;
//        String ss = "Welcome";
//        for (int i = 0; i < ss.length(); i++) {
//            char c = Character.toLowerCase(ss.charAt(i));
//            if (c == 'e'){
//                count++;
//            }else{
//               co++;
//            }
//        }
//        System.out.println(co);
//        System.out.println(count);
//
//    }
////}
//public  class Rough {
//    public static void main(String[] args) {
//       // Scanner input = new Scanner(System.in);
//        char s1 = 'a' + 13;
//        int s2 =  'a' + 13;
//
//        System.out.println(s1);
//        System.out.println(s2);
//
//
//    }
//}

//
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A NUmber:");
//        int num1 = input.nextInt();
//        System.out.println("Print A NUmber:");
//        int num2 = input.nextInt();
//        System.out.println(num2+num1);
//
//
//}

//public class Rough {
//    public static void main(String[] args) {
//        int rem = 'A' + 9 +'a';
//        System.out.println(rem);
//    }
//}



////// Bubble sort

//public class Rough {
//    public static void main(String[] args) {
//        int[] arr = {3,1,5,4,2};
//        int count = 0;
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + "   ");
//        }
//
//            for (int i = 0; i < arr.length; i++) {
//      if(arr[0] > arr[1]) {
//          arr[0] = arr[1];
//          arr[1] = 3;
//      }}
//
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[1] > arr[2]) {
//                arr[1] = arr[2];
//
//            }
//        }
//            for (int j = 0; j < arr.length; j++) {
//                if (arr[2] > arr[3]){
//                    arr[2] = arr[3];
//                    arr[3] = 5;
//                }
//            }
//
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[3] > arr[4]){
//                arr[3] = arr[4];
//                arr[4] = 5;
//
//            }
//
//        }
//
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print("\n Sorted Array "+arr[i]);
//        }
//
//        }
//
//    }

////new  Bubble Sort
//public class Rough {
//    public static void main(String[] args) {
//       int[]  arr ={3,1,5,4,2};
//int temp = 0;
//
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr.length - i; j++) {
//                if (arr[i] > arr[j]) {
//
//                   arr[i] = arr[j];
//
//                }
//
//            }
//            System.out.println(arr[i]+" ");
//        }
//    }
//}
//
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int[] arr ={21,32,43,21,34,15};
//
//        System.out.println("Original Array: ");
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }
//
//        System.out.println("Please Insert The element You Want to Add:  ");
//        int num = input.nextInt();
//        System.out.println("Please Insert The index Number You Want to Add new element: 0 to "+ 5);
//        int num1 = input.nextInt();
//
//        System.out.println("New Array:");
//        for (int i = 0; i <arr.length; i++) {
//          arr[num1] = num;
//            System.out.println(arr[i]);
//        }
//
//    }
//}
import java.util.List;
import java.util.Scanner;

//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int[] arr = {21, 32, 43, 21, 34, 15};
//
//        System.out.println("Original Array: ");
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i] + " ");
//        }
//        System.out.println();
//
//        System.out.print("Please insert the element you want to add: ");
//        int num = input.nextInt();
//
//        System.out.print("Please insert the index (0 to " + arr.length + "): ");
//        int index = input.nextInt();
//
//        // Create new array of size +1
//        int[] newArr = new int[arr.length + 1];
//
//        // Copy elements before the index
//        for (int i = 0; i < index; i++) {
//            newArr[i] = arr[i];
//        }
//
//        // Insert new element
//        newArr[index] = num;
//
//        // Copy remaining elements
//        for (int i = index; i < arr.length; i++) {
//            newArr[i + 1] = arr[i];
//        }
//
//        System.out.println("New Array:");
//        for (int i = 0; i < newArr.length; i++) {
//            System.out.print(newArr[i] + " ");
//        }
//    }
//}

//
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int[] arr = {12,32,19,66,76,34};
//
//        System.out.println("Normal Array: ");
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }
//
////
////        System.out.println("Print a Number You Want To Insert: ");
////        int num = input.nextInt();
//
//        for (int i = 0; i < arr.length + 1; i++) {
////            if (arr[i] == 0){
////                arr[i] = num;
//           }
//        System.out.println(arr.length);
//
////        }
////        System.out.println("Array After Insertion: ");
////        for (int i = 0; i < arr.length; i++) {
//           System.out.println(arr[i]+"  ");
////
////        }
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int[] arr = {12, 64, 74, 52, 43, 22};
//        System.out.println("Original Array");
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i] + " ");
//        }
//        int[] newArr = new int[arr.length + 1];
//
//        System.out.println("Enter the Element You Want Add: ");
//        int num = input.nextInt();
//        System.out.println("Enter the index number between 0 to : "+ newArr.length);
//        int num1 = input.nextInt();
//
//
//
//
//        for (int i = 0; i < arr.length; i++) {
//            newArr[i] = arr[i];
//        }
//        for (int i = 0; i < newArr.length; i++) {
//           // if (newArr[i] == 0) {
//                newArr[num1] = num;
////                break;
////            }
//        }
//
//
//
//        System.out.println("Array After Insertion: ");
//        for (int i = 0; i < newArr.length; i++) {
//            System.out.println(newArr[i]);
//        }
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        long com = 20;
//        long base = 3;
//        double rem = 0;
//
//        rem =Math.pow(base,com);
//        System.out.println(rem);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int num = 99;
//        int count = 0;
//
//        boolean isPrime = false;
//        if (num <= 1){
//            isPrime = false;
//        }else {
//            for (int i = 2; i < num; i++) {
//                if (num % i == 0){
//                    isPrime = true;
//                   count++;
//                }
//
//            }
//
//            System.out.println(count);
//        }
//    }
//}
//public class Rough {
//        public static void main(String[] args) {
//                int[] s = new int[10];
//                int[] q = new int[10];
//                int[] st1 = {23,45,34,29};
//                int[] st2 = {33,45,23,14};
//                for (int i = 0; i < st1.length; i++) {
//
//                }
//                for (int i = 0; i < q.length; i++) {
//                   q[i] = st2[i] + st1[i];
//                }
//
//                for (int i = 0; i < q.length; i++) {
//                        System.out.println(q[i]);
//
//                }
//
//
//                for (int i = 0; i < s.length; i++) {
//                        s[i] = q[i];
//                        System.out.println(s[i]);
//
//                }
//       }}

//public class Rough {
//        public static void main(String[] args) {
//                Scanner input = new Scanner(System.in);
//                System.out.println("Print A Row: ");
//                int rows = input.nextInt();
//
//                for (int i = 1; i <= rows  ; i++) {
//                        for (int j = 1; j <= rows ; j++) {
//                                System.out.print(" * ");
//                        }
//                        System.out.println( );
//                }
//                System.out.println(); // only print space
//
//                for (int i = 1; i <= rows ; i++) {
//                        for (int j = 1; j <= i; j++) {
//                                System.out.print(" * ");
//
//                        }
//                        System.out.println( );
//                }
//
//                System.out.println(); // only print space
//
//                for (int i = 1; i <= rows ; i++) {
//                        for (int j = 1; j <= rows - i ; j++) {
//                                System.out.print(j+"  ");
//                        }
//                        System.out.println( );
//                }
//
//
//                System.out.println( );
//                int num = 5;
//                for (int i = 1; i <= num ; i++) {
//                        for (int j = 1; j <= i ; j++) {
//                                System.out.print(j+" ") ;
//
//                        }
//                         System.out.println();
//                }
//                System.out.println();
//
//
//
//                for (int i = 1; i <= rows; i++) {
//                        for (int j = 1; j <= i ; j++) {
//                                System.out.print(" * ");
//                        }
//                        System.out.println();
//                }
//                for (int i = 1; i < rows; i++) {
//                        for (int j = 1; j <= rows- i ; j++) {
//                                System.out.print(" * ");
//                        }
//                        System.out.println();
//                }
//
//
//
//        }
//
//}

//
//public class Rough {
//    public static void main(String[] args) {
//        array();
//    }
//
//    public static void array() {
//        int[] array = {1,2,3,4,5,6,7,8,9,10};
//
//        // Step 1: Find prime numbers and store them
//        int[] primes = new int[array.length];
//        int count = 0;
//
//        for (int i = 0; i < array.length; i++) {
//            if (isPrime(array[i])) {
//                primes[count] = array[i];
//                count++;
//            }
//        }
//
//        for (int i = 0; i < array.length; i++) {
//            System.out.println(primes[i]);
//
//        }
//
//
//        // Step 2: Print prime numbers in reverse
//        System.out.println("Prime numbers in reverse order:");
//        for (int i = count - 1; i >= 0; i--) {
//            System.out.print(primes[i] + " ");
//        }
//    }
//
//    public static boolean isPrime(int n) {
//        if (n <= 1) return false;
//        for (int i = 2; i <= n / 2; i++) {
//            if (n % i == 0) return false;
//        }
//        return true;
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int num = 6;
//
//        for (int i = 0; i <= num; i++) {
//
//            for (int j = 0; j < num ; j++) {
//                System.out.print(" * ");
//                for (int k = 0; k < num - i; k++) {
//                    System.out.print(" * ");
//                }
//                System.out.println();
//
//            }
//            System.out.println();
//        }
//
//    }
////}
//public class Rough {
//    public static void main(String[] args) {
//         int n = 7; // rows
//        int m = 7; // columns
//        for (int i = 1; i <= n ; i++) {
//            for (int j = 1; j <= n ; j++) {               // rows
//                if (i == 1 || j == 1 || i == 7 || j == 7 || i == 4 || j == 4) {
//                    System.out.print(" * ");
//                }else {
//                    System.out.print("   ");
//                }
//            }
//            System.out.println( );
//
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int n = 5;
//        for (int i = 0; i <= n ; i++) {
//            for (int j = 0; j <= n - i ; j++) {
//                System.out.print(" * ");
//            }
//            System.out.println();
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int n = 5;
//        for (int i = 5; i >= 1 ; i--) {
//            for (int j = 1; j <= i ; j++) {
//                System.out.print(" * ");
//            }
//            System.out.println();
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int n = 5;
//        for (int i = 1; i <= n ; i++) {
//            for (int j = 1; j <= n - i ; j++) { // aplya n chi value ahe 5 - i  i = 1 one space print honar mg next line la 2 space print honar mg next line 3 space print honar
//                System.out.print("  ");
//
//            }
//            for (int j = 0; j <= i  ; j++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//
//        }
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        int n = 5;
//        for (int i = 1; i <= n ; i++) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print(j+" ");
//
//            }
//            System.out.println();
//        }
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        int n = 5;
//        for (int i =5; i >= 1 ; i--) {
//            for (int j = 1; j <= i; j++) {
//                System.out.print(j+" ");
//
//            }
//            System.out.println();
//        }
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        int n = 5;
//        int num = 1;
//        for (int i =1; i <= 5 ; i++) {
//            for (int j = 1; j <= i; j= j+1) {
//                System.out.print(num +" ");
//                num++;
//
//            }
//            System.out.println();
//        }
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        int n = 5;
//
//        for (int i = 1; i < 5 ; i++) {
//            for (int j = 1; j <= i; j++) {
//                int sum = i + j;
//                if (sum % 2 == 0){
//                    System.out.print(" 1 ");
//                }else {
//                    System.out.print(" 0 ");
//                }
//            }
//            System.out.println();
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int n = 6;
//
//        //upper half
//        for (int i = 1; i <= n ; i++) {
//            //1st half
//            for (int j = 1; j <= n ; j++) {
//                System.out.print(" * ");
//            }
//            //spaces
//            int spaces = 2 * (n - 1);
//            for (int j = 0; j <= spaces ; j++) {
//                System.out.print(" ");
//            }
//            //2nd part
//            for (int j = 1; j <= i ; j++) {
//                System.out.print(" ");
//
//            }
//            System.out.println( );
//    }
//
//}
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Number : ");
//        int num = input.nextInt();
//        int sum = 0;
//        int original = num;
//
//        for (int i = 1; i <  num; i++) {
//            if (num % i == 0){
//                sum += i;
//            }
//
//        }
//        //System.out.println(sum);
//        if (sum == num){
//            System.out.println("Perfect Number");
//        }else{
//            System.out.println("Not Perfect");
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        String s = "Hello";
//        int id = System.identityHashCode(s);
//        System.out.println("Pseudo address of s: 0x" + Integer.toHexString(id));
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int n = 5;
//        for (int i = 1; i <= n ; i++) {
//            for (int j = 1; j <= n - i; j++) {
//                System.out.print("  ");  // single space dila tar pyramid print hoto  double space dila half traingle print hot
//            }
//            for (int j = 1; j <= i ; j++) {
//                System.out.print("* ");
//
//            }
//            System.out.println();
//
//        }
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int n = 5;
//        for (int i = 5; i >= 1 ; i--) {
//            for (int j = 1; j <= n - i; j++) {
//                System.out.print(" ");
//            }
//            for (int j = 1; j <= i ; j++) {
//                System.out.print(" * ");
//
//            }
//            System.out.println();
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int n = 6;
//        for (int i = 0; i <= n; i++) {
//            for (int j = 0; j <= n - i; j++) {
//                System.out.print(" ");
//            }
//            for (int j = 0; j <= i; j++) {
//                if (i == 6 || j == i || j == 0) {
//                    System.out.print("* ");
//               } else {
//                    System.out.print("  ");
//                }
//
//
//            }

//            System.out.println();
//        }
//    }
//
//}
//public class Rough {
//    public static void main(String[] args) {
//        String str = "madam";  // Example input
//        StringBuilder sb = new StringBuilder(str);
//        String reversed = sb.reverse().toString();
//
//        if (str.equals(reversed)) {
//            System.out.println("String is palindrome");
//        } else {
//            System.out.println("Not palindrome");
//        }
//    }
//}
//public class Rough {
//    public static  int factorial(int n){
//        if (n == 0|| n == 1){
//            return 1;
//        }else {
//            return n * factorial(n - 1);
//        }
//
//
//    }
//    public static void main(String[] args) {
//        int num = 5;
//
//        System.out.println(factorial(num));
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int[] arr = {12,11,21,15,14};
//        int count = 0;
//        int count1 = arr[0];
//
//        for (int i = 0; i < arr.length; i++) {
//                     if (arr[i] > count){
//                         count = arr[i];
//
//                     }
//        }
//
//        for (int i = 0; i < arr.length; i++) {
//            if (count1 > arr[i] ){
//                count1 = arr[i];
//
//            }
//        }
//
//
//
//        System.out.println("Gratest Value in the array: "+count);
//        System.out.println("largest value in the array: "+count1);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        // StringBuilder  sb = new  StringBuilder("Welcome");
//        String name = "Welcome i am the java developer";
//        int vowels = 0;
//        int consononts = 0;
//
//        //char ch = name.toLowerCase().charAt(name.length());
//        for (int i = 0; i < name.length(); i++) {
//            char ch = name.toLowerCase().charAt(i);
//            if (ch == 'a'||ch == 'e'|| ch == 'i'|| ch == 'o'||ch =='u'){
//                  vowels++;
//              }else{
//                  consononts++;
//              }
//        }
//        System.out.println(vowels);
//        System.out.println(consononts);
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int[] arr ={12,34,22,21,34,12};
//        int dup = arr[0];
//        int[] newArr = {};
//
//        newArr = arr;
//
////        for (int i = 0; i < arr.length; i++) {
//           System.out.println(newArr[i]);
////        }
//
//
//
//        for (int i = 0; i < arr.length; i++) {
//            if(arr[i] == newArr[i]){
//                dup = arr[i];
//            }
//            System.out.println(dup);
//        }
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int[] arr ={1,2,3,5,6,7};
//        for (int i = arr.length- 1; i >=0 ; i--) {
//            System.out.println(arr[i]);
//
//        }
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        String s1 = "onkar";
//        String rev = "";
//        for (int i = s1.length()-1; i >=0 ; i--) {
//           rev = rev+ s1.charAt(i);
//        }
//        System.out.println(rev);
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//
//        System.out.println(
//                "" + (char)0b01001000 + (char)0b01100101 + (char)0b01101100 +
//                        (char)0b01101100 + (char)0b01101111 + " " +
//                        (char)0b01010111 + (char)0b01101111 + (char)0b01110010 +
//                        (char)0b01101100 + (char)0b01100100
//        );
//    }

//public class Rough {
//    public static void main(String[] args) {
//        int[] arr = {21,22,33,22,33};
//
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i + 1; j < arr.length; j++) {
//                if (arr[i] == arr[j]){
//                    System.out.println(arr[i]);
//                    break;
//                }
//
//            }
//
//        }
//
//    }
//}

//public class Rough {
//    public static void main(String[] args) {
//        int[] arr = {12, 31, 56, 22, 5};
//        int num1 = 0;
//        int num2 = arr[0];
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] > num1) {
//                num1 = arr[i];
//            }
//
//        }
//        for (int i = 0; i < arr.length; i++) {
//            if (num2 > arr[i] && arr[i] != num1){
//                num2 = arr[i];
//
//
//            }
//        }
//
//
//        System.out.println("1st Largest Number: " + num1);
//            System.out.println("Second largest number is: " + num2);
//
//
//    }
//
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print Your name: ");
//        String name = input.next();
//        System.out.println("How many times you want Print: ");
//        int num = input.nextInt();
//
//        for (int i = 1; i <= num; i++) {
//            System.out.println(name);
//        }

//    }
//}
//public
//class Rough {
//    public static void main(String[] args) {
//        int n  = 3;
//        int c=0;
//        for (int i = 0; i < n; i++) {
//   c =    i*i*i*i+2;
//        }
//        System.out.println(c);
//    }
//}
//public class Rough {
//    public static  int add(int a, int b){
//        return  a+ b;
//    }
//    public static double add(double a , double b, double c){
//        return a+ b+c;
//    }
//    public static int mul(int a, int b){
//        return a * b;
//    }
//
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int num = input.nextInt();
//        int num1 = input.nextInt();
//        for (int i = 0; i < 10 ; i++) {
//            int num = input.nextInt();
//            int num1 = input.nextInt();
//            System.out.println(add(num, num1));
//            break;
//        }
//        System.out.println(add(5,6));
//        System.out.println(add(15,3,7));
//        System.out.println(mul(5,5));
//    }
//}
//class example {
//    String name;
//    int age;
//
//
//    example(String a, int b) {
//        name = a;
//        age = b;
//    }
//    void display(){
//        System.out.println("Name: "+name);
//        System.out.println("age: "+age);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        example ex = new example("Onkar", 23);
//        ex.display();
//    }
//}
//class parent{
//    int a = 10;
//    void show(){
//        System.out.println("Parent");
//    }
//    class child extends parent{
//    int b = 20;
//    void show() {
//        System.out.println("child");
//    }
//    }
//
//    public static void main(String[] args) {
//        parent p1 = new parent();
//        p1.show();
//        System.out.println(p1.a);
//    }
//
//}
//public class Rough {
//    public static void main(String[] args) {
//        int a = 5,b=3;
//        int c = a/b * b;  // expression ambiguity
//        int d = (a/b)*b;
//        System.out.println(c);
//        System.out.println(d);
//    }
//}
//    class Test{
//    void show(int a ,  int b){}
//    void show(double a ,int b){}
//}
//public class Rough {
//    public static void main(String[] args) {
//        Test t = new Test();
//        t.show(5,10);
//    }
//
//}

//public class Rough {
//    public static void main(String[] args) {
//        int count = 0;
//        int[] arr = {12,34,21,12,23,34};
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i + 1; j < arr.length ; j++) { // j = 0 pasun chalu zala tar tar to first element la pn compare karin tychymul to i + 1  karaycha mg to 12 sobat sagle pudche number compare karto
//                if (arr[i] == arr[j]){
//                    count = arr[i];
//
//
//                }
//
//            }
//            System.out.println(count);
//        }
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int[] arr = {12, 34, 25, 11, 23};
//        int first = 0;
//        int second = 0;
//
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] > first) {
//                second = first;  // update second largest
//                first = arr[i];  // update largest
//            } else if (arr[i] > second && arr[i] != first) {
//                second = arr[i]; // update second largest only
//            }
//        }
//        System.out.println(first);
//        System.out.println(second);
//    }
//}
//
//        System.out.println("Largest number: " + first);
//        System.out.println("Second largest number: " + second);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        String s1 = "madam";
//        String rev = "";
//        for (int i = s1.length()- 1; i >= 0 ;  i--) {
//            char ch  = s1.charAt(i);
//            rev = rev + ch;
//        }
//        System.out.println(rev);
//
//        if (s1.equals(rev)){
//            System.out.println("String Is Palindrome");
//        }else {
//            System.out.println("Not Palindrome");
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int num = 123;
//        int com = 3;
//        int sum = 0;
//        int rem = 0;
//        double rev = 0;
//        for (; num != 0; num = num / 10){
//            rem  = num % 10;
//            rev = Math.pow(rem,com);
//            sum += rev;
//        }
//        System.out.println(sum);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int n = 5;
//        for (int i = 0; i <= n ; i++) {
//            for (int j = 0; j <= n - i; j++) {
//                System.out.print("  ");
//            }
//            for (int j = 0; j <= i; j++) {
//                System.out.print(" *");
//            }
//            System.out.println();
//
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int num = input.nextInt();
//         if (num  == 0){
//             System.out.println("It's Zero");
//         } else if (num < 0) {
//             System.out.println("Negative Number");
//
//         }else {
//             System.out.println("Positive Number");
//         }
//    }
//
//}

//public class Rough {
//    public static void main(String[] args) {
//        int[] arr ={21,32,12,34,22,13};
//        int[] even = new int[arr.length];
//        int[] odd = new int[arr.length];
//
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] % 2 == 0){
//                System.out.println("Even Number: "+ arr[i]);
//            }else{
//                System.out.println("Odd Number: " + arr[i]);
//            }
//
//        }
//        for (int i = 0; i < odd.length; i++) {
//            System.out.println(odd[i]);
//
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int[] arr = {21, 32, 12, 34, 22, 13};
//
//        for (int num : arr) {                     // enhanced for-loop
//            System.out.println((num % 2 == 0 ? "Even" : "Odd") + " Number: " + num);
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int[] newArr = new int[10];
//        int[] newArr1 = new int[10];
//        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        for (int i = 0; i < arr.length; i++) {
//          if (isPrime(arr[i])){
//              newArr[i] = arr[i];
//          }else {
//              newArr[i] = 0;
//          }
//        }
//        for (int i = 0; i < newArr.length; i++) {
//            if (newArr[i] == 0){
//                System.out.println( );
//            }
//            else {
//                 System.out.print(newArr[i]+" ");
//
//            }
//
//        }
//
//
//
//        }
//        public static boolean isPrime(int n){
//        if (n <= 1){
//            return  false;
//        }else {
//            for (int i = 2; i < n ; i++) {
//                if (n % i == 0) {
//                    return  false;
//                }
//
//            }
//        }
//        return true;
//        }
//    }
//// Write a Java program to find and print all Armstrong numbers between 1 and 1000.
//public class Rough {
//    public static void main(String[] args) {
//        int num = 1000;
//        for (int i = 1; i <= num ; i++) {
//          if (isArmstrong(i)) {
//              System.out.println(i);
//          }
//
//        }
//
//
//    }
//    public static boolean isArmstrong(int n){
//        int com = 3;
//        double count = 0;
//        int rem = 0;
//        int sum = 0;
//
//       int original = n;
//       if (n <= 1){
//           return false;
//       }else{
//       for (;n != 0; n = n / 10) {
//           rem = n % 10;
//           count = Math.pow(rem, com);
//           sum += count;
//       }
//       if (sum == original){
//           return  true;
//       }else {
//           return false;
//       }
//       }
//
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        System.out.println("Print A Number: ");
//        int num = in.nextInt();
//        int original = num;
//
//        int rem = 0;
//        double count = 0;
//        int sum = 0;
//        int com = 3;
//
//        for (;num != 0; num = num / 10){
//            rem = num % 10;
//            count = Math.pow(rem,com);
//            sum += count;
//
//        }
//
//        if (original == sum){
//            System.out.println("Armstrong Number");
//        }else{
//            System.out.println("Not Armstrong15");
//        }
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        System.out.println("Print A Number: ");
//        int num = in.nextInt();
//        int rev = 0;
//        int rem = 0;
//int original = num;
//        for (; num != 0; num = num / 10){
//             rem = num % 10;
//            rev = rev * 10 + rem;
//        }
//        if (rev == original){
//            System.out.println("Palindrome ");
//        }else{
//            System.out.println("Not Palindrome");
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int[] arr ={ 2,4,5,3,2,1,7,5};
//        int lar = 0;
//        int small = arr[0];
//        for (int i = 0; i < arr.length; i++) {
//      if (arr[i] > lar){
//           lar = arr[i];
// }
//        }
//        System.out.println("Largest Element In the array is: "+ lar);
//        for (int i = 0; i < arr.length; i++) {
//            if (small > arr[i]){
//                small = arr[i];
//            }
//
//        }
//        System.out.println("Smallest Number In the Array : "+small);
//    }
//
//}

//public  class Rough {
//    public static void main(String[] args) {
//        String in = "Hello 123";
//        int vow =0;
//        int consonants = 0;
//        for (int i = 0; i < in.length(); i++) {
//            char c =Character .toLowerCase(in.charAt(i));
//if (Character.isLetter(c)) {
//    if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
//        vow++;
//    } else {
//        consonants++;
//    }
//}
//        }
//        System.out.println(vow);
//        System.out.println(consonants);
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        int[] arr ={1,2,3,4,5,6,7,8,9,10};
//        int sumOfEven = 0;
//        int sumOfOdd = 0;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] % 2 == 0){
//                sumOfEven += arr[i];
//            }else{
//                sumOfOdd +=arr[i];
//            }
//
//        }
//               System.out.println("Sum of Even Numbers In the Array: "+sumOfEven);
//               System.out.println("Sum of Odd Numbers In The Array: "+sumOfOdd);
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        int[] arr = {1, 2, 3, 4, 5, 6, 7,3,2,1};
//        int sumOfEven = 0;
//        int sumOfOdd = 0;
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = i + 1; j <arr.length ; j++) {
//   if (arr[i] == arr[j]){
//       System.out.println(arr[i]);
//   }
//            }
//
//        }
//    }
//        }
/// / Bubble Sort
/////// as kahitari karaych jo array madhla saglyat motha element ahe to last la gela pahije
//public class Rough {
//    public static void main(String[] args) {
//        int[] arr = {7, 8, 3, 1, 2};
//        for (int i = 0; i < arr.length - 1 ; i++) { // outer loop
//            for (int j = 0; j < arr.length - i - 1; j++) { // inner loop
//                if (arr [j] > arr[j +1]){
//                    // swap
//                    int swap = arr[j];
//                     arr[j] = arr[j + 1];
//                      arr[j +1 ] = swap;
//                } } }
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//
//        }
//
//
//    }
//}
/// /  Selection Sort
/// / selection sort jo element saglyat motha ahe to arr[0] index la ghyacha

//public class Rough {
//    public static void main(String[] args) {
//        int[] arr ={7,8,3,1,2};
//        for (int i = 0; i < arr.length - 1; i++) {
//            int smallest = i;
//            for (int j = i + 1; j <arr.length ; j++) {
//            if (arr[smallest] > arr[j]){
//                smallest = j;
//            }
//            }
//            int temp = arr[smallest];
//            arr[smallest] = arr[i];
//            arr[i]  = temp;
//        }
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//
//        }
//    }
//}
//public class Rough {
//     public static void main(String[] args) {
//        int n = 5;
//        for (int i = 0; i <= 5 ; i++) {
//            for (int j = 0; j < n - i ; j++) {
//                System.out.print("  ");
//
//              }
//              for (int j = 0; j <= i ; j++) {
//                  System.out.print("* ");
//
//              }
//              System.out.println();
//
//          }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int count = 0;
//
//        System.out.println("Palindrome Number Founder Between 1 To 1000");
//        for (int i = 1; i <= 500 ; i++) {
//          if (isPalindrome(i)){
//              System.out.println(i);
//              count++;
//          }
//
//        }
//        System.out.println("Total Numbers of palindrome between 1 To 1000: "+count);
//
//    }
//
//
//
//
//
//
//
//
//    public static boolean isPalindrome(int n){
//         int org = n;
//        int rev = 0;
//        for(;n != 0; n = n/ 10){
//            int rem = n % 10;
//            rev = rev * 10 + rem;
//        }
//        if (rev == org){
//            return  true;
//
//        }else{
//            return  false;
//        }
//
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        int[] arr ={12,21,23,12,11};
//        int first = 0;
//        int second = 0;
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] > first) {
//                second = first;   // move old first to second
//                first = arr[i];   // update first
//            } else if (arr[i] > second && arr[i] != first) {
//                second = arr[i];  // update second largest
//            }
//        }
//
//        System.out.println("First Largest Number In the array: "+first);
//        System.out.println("Second Largest Number In the array: "+second);
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        int[] arr = {7,8,3,1,2};
//        for (int i = 0; i < arr.length - 1; i++) {
//            for (int j = 0; j <arr.length - i - 1; j++) {
//                if (arr[j] > arr[j + 1]){
//                    int swap = arr[j];
//                    arr[j] = arr[j + 1];
//                    arr[j + 1] = swap;
//                }
//
//            }
//
//            }
//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print a name: ");
//        String s = input.next();
//        char ch =s.charAt(0);
//       // String s1 =  "onkar";
//        for (int i = s.length() - 1; i >= 0 ; i--) {
//  ch = s.charAt(i);
//            System.out.print(ch);
//        }
//        System.out.println(ch);
//
//
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int[] arr = {3,7,8,9,5};
//        Scanner input = new Scanner(System.in);
//        int first = 0;
//        int second = 0;
//        System.out.println("What Is your target: ");
//        int target = input.nextInt();
//        for (int i = 0; i < arr.length - 1; i++) {
//            for (int j = 0; j < arr.length - i - 1; j++) {
//                if (arr[i] + arr[j] == target){
//                   first= arr[j];
//                 second  = arr[i];
//
//                }
//
//
//        }
//
//        for (int i = 0; i <arr.length ; i++) {
//            if (arr[i] == first){
//                System.out.println(i);
//            }
//        }
//        for (int i = 0; i <arr.length ; i++) {
//            if (arr[i] == second) {
//                System.out.println(i);
//            }
//        }
//     }
//}
//import java.util.Scanner;
//class Solution {
//    public static void main(String[] args){
//        boolean isPalindrome = true;
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Number: ");
//        int num = input.nextInt();
//        int rev = 0;
//        int rem = 0;
//        int org = num;
//
//
//        for(; num != 0; num = num / 10){
//            rem = num % 10;
//            rev = rev * 10 + rem;
//
//        }
//        System.out.println(rev);
//        if(org == rev){
//            System.out.println(isPalindrome = true);
//        }else{
//            System.out.println(isPalindrome = false);
//        }
//    }
//}
////import java.util.Scanner;
//public class Rough{
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print a Number: ");
//        int num = input.nextInt();
//        if (isPalindrome(num)) {
//            System.out.println(num + " Num is Palindrome");
//        } else {
//            System.out.println(num +" is Not Palindrome ");
//        }
//    }
//
//    public static boolean isPalindrome(int x) {
//                    int rem = 0;
//                    int rev = 0;
//                    int org = x;
//                    for (; x != 0; x = x / 10) {
//                        rem = x % 10;
//                        rev = rev * 10 + rem;
//                    }
//                return rev == org;
//                    }
//                    }
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print your age : ");
//        long num = input.nextInt();
//    num += 5;
//        System.out.println("Your age => "+ num);
//    }
//}





//
//        for(int i = 0; i < nums.length; i++){
//            for(int j = i + 1; j<nums.length; j++){
//                if(nums[i] == nums[j]){
//                    System.out.println(nums[i]+" ");
//                }
//            }
// public class Rough {
//    public static void main(String[] args) {
//        int[] nums = {1,1,2};
//        Solution obj = new Solution();
//        obj.removeDuplicates(nums);
//    }
//}
//
//
//class Solution {
//     public int removeDuplicates(int[] nums) {
//
//         for (int i = 0; i < nums.length; i++) {
//                    for (int j = i + 1; j < nums.length; j++) {
//                        if (nums[i] == nums[j]) {
//                            System.out.println("Duplicate "+ nums[i]);
//                        }else{
//                            System.out.println("org "+ nums[1]);
//                        }
//                    }
//                }
//
//                return 0;
//            }
//
//        }
//public class Rough {
//    public static void main(String[] args) {
//        double x = 8;
//        int sum = (int) Math.sqrt(x);
//        System.out.println(Math.round(sum));
//
//    }
//class Solution {
//    public int mySqrt(int x) {
//        x = (int) Math.sqrt(x);
//        x = Math.round(x);
//
//    return x;
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        for (int i = 1; i <= 1000; i++) {
//            if (i % 2 ==0){
//                System.out.print(i+" ");
//            } else if (i % 3 == 0) {
//                System.out.println(i);
//            }else {
//                System.out.println("Another NUmber"+ i);
//            }
//
//        }
//    }
//}
///  2D Array
//public class Rough {
//    public static void main(String[] args) {
//
//        int[][] arr = {{1,2,3},{6,8,9}};
//        for (int i = 0; i < arr.length; i++) {
//            for (int j = 0; j < arr[i].length; j++) {
//                System.out.println(arr[i][j]);
//            }
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//int num = 1000;
//int count = 0;
//int[] arr = new int[1000];
//        for (int i = 1; i <= num ; i++) {
//            if (i % 5 == 0){
//                count++;
//            }else {
//                arr[i] = i;
//            }
//
//        }
//        System.out.print("Is Number: "+count);
//        System.out.println();
//        for (int i = 0; i < arr.length; i++) {
//            if (arr[i] == 0){
//                System.out.print(" ");
//            }else{
//                System.out.print(arr[i]+" ");
//            }
//            ;
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        for (int i = 1; i < 10; i++) {
//            her();
//        }
//        hello();
//        he();
//
//    }
//
//    public static void hello() {
//        System.out.println("Hello World");
//    }
//
//    static int he() {
//        System.out.println("Hello");
//        return 0;
//    }
//
//    static int her() {
//        System.out.println("Sidhu");
//        return 0;
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        char ch = 'A';
//        int num  = 1;
//        int add = ch + num;
//        System.out.println(add);
//    }
//}

//
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Enter a Number: ");
//        int num = input.nextInt();
//        int original = num;
//        int rem = 0;
//        int count = 0;
//
//
//
//
//
//        for(;num != 0; num = num / 10){
//             rem = num % 10;
//             count += rem * rem * rem;
//
//        }
//        System.out.println(count);
//        if (original == count ){
//            System.out.println("Armstrong Number");
//        }else{
//            System.out.println("Not Armstrong");
//        }
//
//
//    }
//
//
//}
//public class Rough {
//    public static void main(String[] args) {
//        int num = 67;
//        int original = num;
//        int rev = 0;
//        for (; num != 0; num = num / 10){
//            int rem = num % 10;
//            rev = rev * 10 + rem;
//
//        }
//        System.out.println(rev);
//        if (original == rev){
//            System.out.println("Number Is Palindrome "+original);
//        }else{
//            System.out.println("Number Is Not Palindrome "+original);
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        String s1 = "madam";
//        String s2 = "";
//
//        for (int i = s1.length() - 1; i >= 0; i--) {
//            s2 =s2 + s1.charAt(i);
//
//        }
//        System.out.println(s2);
//        if (s1.equals(s2)){
//            System.out.println("String is Palindrome");
//        }else{
//            System.out.println("String Is Not Palindrome");
//        }
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        String s1 = " hello  i am a java developer";
//        int vowels = 0;
//        int consonants = 0;
//        s1 =s1.toLowerCase();
//        for (int i = 0; i < s1.length(); i++) {
//            char ch = s1.charAt(i);
//            if (ch >= 'a' && ch <= 'z') {
//                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
//                    vowels++;
//                } else {
//                    consonants++;
//                }
//
//            }
//        }
//        System.out.println(vowels);
//        System.out.println(consonants);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        int count = 0;
//        for (int i = 1; i <= 5 ; i++) {
//            System.out.println("print a "+ i +" number: ");
//            int num = input.nextInt();
//            count += num;
//
//        }
//        System.out.println("Addition of 5 numbers: "+count);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int n = 5;
//        for (int i = 1; i <= 5; i++) {
//            for (int j = 1; j <= n - i; j++) {
//                System.out.print("  ");
//            }
//            for (int j = 1; j <= i; j++) {
//                System.out.print("* ");
//
//            }
//            System.out.println();
//
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        try {
//
//
//            System.out.println("Print a 1st number to find a lcm: ");
//            int num = input.nextInt();
//            System.out.println("Print a 2nd  number to find a lcm: ");
//            int num2 = input.nextInt();
//            double addAll = num * 3.14 ;
//            System.out.println(addAll);
//            int sum = 0;
////        int num = 39;
////        int num2 = 45;
//            for (int i = 1; i <= 100; i++) {
//                sum = i * num;
//                if (sum % num2 == 0) {
//                    break;
//                }
//            }
//            System.out.println("is LCM of " + num + " and " + num2 + " is : " + sum);
//        } catch (Exception e) {
//            System.out.println("System error");
//        }
//    }
//
//}



//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("Print A Number to find all prime numbers : ");
//        int num = input.nextInt();
//        int count = 0;
//        for (int i = 2; i < num ; i++) {
//            if (isPrime1(i)){
//                System.out.println(i);
//                count++;
//            }
//        }
//        System.out.println(count +" numbers  is prime between  0 to "+ num);
//    }
//    public static boolean isPrime1(int num) {
//        boolean isPrime = true;
//
//        if (num <= 1) {
//            isPrime = false;
//        } else {
//            for (int i = 2; i < num; i++) {
//                if (num % i == 0) {
//                    isPrime = false;
//                }
//            }
//        }
//
////        if (isPrime) {
////            System.out.println("Prime Number ");
////        } else {
////            System.out.println("Not Prime");
////        }
//
//return isPrime;
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        try {
//            int num = 10;
//            int count = 0;
//
//            for (int i = 1; i <= num; i++) {
//                if (isOdd(i)) {
//                    System.out.println(i);
//                    count++;
//                }
//            }
//            System.out.println(count);
//        }catch (Exception e){
//            System.out.println("error comes");
//        }
//
//
//    }
//    public static boolean isOdd (int n){
//        if (n % 2 == 1){
//        return true;
//        }else{
//            return false;
//        }
//
//    }
//}
//public  class Rough {
//    public static void main(String[] args) {
//        int num  = 10;
//        for (int i = 2; i <= num ; i=i+2) {
//            System.out.println(i);
//
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int a = 5;
//        int b = 9;
//        System.out.println(twoSum(a,b));
//
//    }
//    public static int twoSum(int a ,int b){
//         int c = a + b;
//        return c;
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//       String s1 = "katar";
//       String s2 = "";
//        for (int i = s1.length() - 1; i >= 0 ; i--) {
//         s2 = s2+s1.charAt(i);
//        }
//        System.out.println(s2);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int InvestmentAmount = 200;
//        int totalValue = 0;
//        int monthValue = 0;
//        int parcent = 5;
//        for (int i = 1; i <= 31 ; i++) {
//            totalValue = (200/100) * parcent;
//            monthValue = totalValue + InvestmentAmount;
//            InvestmentAmount = monthValue;
//
//
//        }
//        System.out.println(InvestmentAmount);
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        List<Integer>  list = new ArrayList<>();
//        list.add(55);
//        list.add(23);
//        list.add(39);
//        list.add(41);
//        System.out.println(list.stream().sorted());
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int[] arr = {12,32,45,11,22};
//        for (int i = 0; i < arr.length-1; i++) {
//
//
//        }
//    }
//}
    /// / It Is Merge Sort
    /// where is rough word is rough = MergeSort  we can used
//public class Rough {
//
//    // Function to merge two halves
//    void merge(int arr[], int left, int mid, int right) {
//        int n1 = mid - left + 1;
//        int n2 = right - mid;
//
//        int L[] = new int[n1];
//        int R[] = new int[n2];
//
//        // Copy data to temp arrays
//        for (int i = 0; i < n1; ++i)
//            L[i] = arr[left + i];
//        for (int j = 0; j < n2; ++j)
//            R[j] = arr[mid + 1 + j];
//
//        // Merge the temp arrays
//        int i = 0, j = 0;
//        int k = left;
//        while (i < n1 && j < n2) {
//            if (L[i] <= R[j]) {
//                arr[k] = L[i];
//                i++;
//            } else {
//                arr[k] = R[j];
//                j++;
//            }
//            k++;
//        }
//
//        // Copy remaining elements
//        while (i < n1) {
//            arr[k] = L[i];
//            i++;
//            k++;
//        }
//
//        while (j < n2) {
//            arr[k] = R[j];
//            j++;
//            k++;
//        }
//    }
//
//    // Main function that sorts arr[left...right]
//    void sort(int arr[], int left, int right) {
//        if (left < right) {
//            int mid = (left + right) / 2;
//
//            sort(arr, left, mid);
//            sort(arr, mid + 1, right);
//
//            merge(arr, left, mid, right);
//        }
//    }
//
//    // Print array
//    static void printArray(int arr[]) {
//        for (int i : arr)
//            System.out.print(i + " ");
//        System.out.println();
//    }
//
//    // Driver code
//    public static void main(String args[]) {
//        int arr[] = {38, 27, 43, 3, 9, 82, 10};
//        System.out.println("Original Array:");
//        printArray(arr);
//
//        Rough ob = new Rough();
//        ob.sort(arr, 0, arr.length - 1);
//
//        System.out.println("\nSorted Array:");
//        printArray(arr);
//    }
//}
//public class Rough {
//        public static void main(String[] args) {
//            int vowels = 0;
//            int overallWords = 0;
//            int consonants = 0;
//            String s1 = "hello World my Name Onkar Rajenda Dale I am a full stack java developer";
//            for (int i = 1; i <s1.length() ; i++) {
//                 char ch = s1.charAt(i);
//                 if (ch == 'a'||ch == 'e'||ch == 'i'||ch == 'o'||ch == 'u'){
//                     vowels++;
//                     overallWords++;
//                 }else{
//                     consonants++;
//                     overallWords++;
//                 }
//
//            }
//            System.out.println(vowels);
//            System.out.println(consonants);
//            System.out.println("Overall letters = "+ overallWords);
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            try{
//            int[] arr ={21,31,29,75,11,23};
//            for (int i = arr.length - 1; i >=0; i--) {
//                System.out.println(arr[i]);
//            }
//            } catch (Exception e) {
//                System.out.println("error al rav");
//            }finally {
//                System.out.println("I ll be always executed");
//            }
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            String s1 = new String("Hello World");
//            s1= new String(" am Original");
//            s1= new String("World");
//            System.out.println(s1);
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            for(;;){
//                System.out.println(5);
//            }
//        }
//}


//public class Rough {
//        public static void main(String[] args) {
//            int arr[] = {12,34,55,12,48,34};
//            int j = 0;
//            for (int i = 0; i < arr.length -1; i++) {
//                if (arr[i] != j){
//                    j++;
//                    int temp = arr[j];
//                    arr[j] = arr[i];
//                    arr[i] = temp;
//                }
//                for ( j = 0; j < i; j++) {
//                    System.out.println(arr[j]+" duplicate numbers");
//                }
//            }
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            int arr[] = {12,34,55,12,48,34};
//            for (int i = 0; i < arr.length -1; i++) {
//                for (int j = i + 1 ; j <arr.length-1; j++) {
//                if (arr[i] == arr[j+1]) {
//                    System.out.println(arr[i] + " duplicate element");
//                }
//                }
//
//            }
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            array();
//        }
//
//        public static void array() {
//            int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//
//            // Step 1: Find prime numbers and store them
//            int[] primes = new int[array.length];
//            int count = 0;
//
//            for (int i = 0; i < array.length; i++) {
//                if (isPrime(array[i])) {
//                    primes[count] = array[i];
//                    count++;
//                }
//            }
//
//            for (int i = 0; i < array.length; i++) {
//                System.out.println(primes[i]);
//
//            }
//
//
//            // Step 2: Print prime numbers in reverse
//            System.out.println("Prime numbers in reverse order:");
//            for (int i = count - 1; i >= 0; i--) {
//                System.out.print(primes[i] + " ");
//            }
//        }
//    }
//public class Rough {
//        public static void main(String[] args) {
//            int arr[] = {2,32,18,17,5};
//            int newArr[] = new int[arr.length];
//            for (int i = 0; i < arr.length; i++) {
//                if (isPrime(arr[i])){
//                    newArr[i] = arr[i];
//                    System.out.println(arr[i]+" Prime Numbers");
//
//                }else{
//                    System.out.println(arr[i]+" Not prime Numbers ");
//                }
//            }
//            for (int i = 0; i < newArr.length; i++) {
//                System.out.println(newArr[i]);
//            }
//
//
//        }
//        public static boolean isPrime(int x){
//            if (x <= 1){
//                 return false;
//            }else {
//                for (int i = 2; i < x ; i++) {
//                    if (x % i == 0){
//                        return false;
//                    }
//
//                }
//            }
//            return true;
//        }
//
//}
//public class Rough {
//        public static void main(String[] args) {
//            int num = 20;
//            int add = 0;
//            for (int i = 1; i <= 15; i--) {
//                add += i;
//
//            }
//            System.out.println(add);
//            float all = add/num;
//            System.out.println(all);
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            for (int i = 'A' - '@'; i <'e' ; i++) {
//                System.out.println(i);
//
//                }
//            System.out.println();
//            for (int j = 1; j <=100 ; j++) {
//                System.out.println(j);
//
//            }
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            int arr[] = {25,10,15,30,20};
//            int arr1[] = new int[arr.length];
//            int arr2[] = new int[arr.length];
//            int pivot = arr.length-1;
//            int SortedArray[] = new int[arr.length];
//            int count = 0;
//            //System.out.println(arr[n]);
//
//            for (int i = 0; i < arr.length -1; i++) {
//                if (arr[i] >= arr[pivot]){
//                    arr1[i] =arr[i];
//                }else{
//                    arr2[i] = arr[i];
//                    count++;
//                }
//            }
//            SortedArray[count] = arr[pivot];
//
//            for (int i = 0; i < arr.length; i++) {
//                System.out.println(arr1[i]+" first array");
//
//            }
//            for (int i = 0; i < arr.length; i++) {
//                System.out.println(arr2[i] +" second array");
//            }
//
//            for (int i = 0; i < arr.length; i++) {
//                SortedArray[i] = arr1[i];
//
//            }
//            for (int i = 0; i < arr.length; i++) {
//                SortedArray[i] = arr2[i];
//
//
//            }
//            for (int i = 0; i < arr.length; i++) {
//                System.out.println(SortedArray[i]);
//            }
//
//            }
//        }
//public  class Rough {
//        public static void main(String[] args) {
//            int num = 121;
//
//            if (isArmstrong(num)){
//                System.out.println("yes,  It is ArmStrong");
//            }else{
//                System.out.println("Not, It is Not ArmsStrong");
//            }
//        }
//        public static boolean isArmstrong(int x){
//            int sum = 0;
//            int original = x;
//            for (; x != 0; x = x/10){
//                int rem = x % 10;
//                sum += rem * rem * rem;
//            }
//            if (sum == original) {
//                return true;
//            }
//            return false;
//        }
//
//}
//public class Rough {
//        public static void main(String[] args) {
//            String s1 = "madam";
//            if (isPali(s1)){
//                System.out.println("yes");
//            }else{
//                System.out.println("Not");
//            }
//
//        }
//        public static boolean isPali(String s1){
//            String s2 = "";
//            for (int i = s1.length()-1; i >= 0 ; i--) {
//                char ch = s1.charAt(i);
//                s2 = s2+ch;
//            }
//            if (s2.equals(s1)){
//                return true;
//            }
//            return false;
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            int arr[] = {25 ,10 ,35 ,24 ,11};
//            int gratest = 0;
//            int secondGratest = 0;
//            for (int i = 0; i < arr.length; i++) {
//         if (arr[i] > gratest) {
//             gratest = arr[i];
//         }
//            }
//            for (int i = 0; i < arr.length; i++) {
//                if (arr[i] > secondGratest && arr[i] != gratest){
//                    secondGratest = arr[i];
//                }
//
//            }
//            System.out.println(gratest);
//            System.out.println(secondGratest);
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            String s1 = "Hello World";
//            int voewls = 0;
//            int consononts = 0;
//
//            for (int i = 0; i <s1.length(); i++) {
//                char ch =s1.charAt(i);
//                if (ch == 'a'|| ch == 'e' || ch == 'i'|| ch == 'o' ||ch =='u'){
//                    voewls++;
//                }else{
//                    consononts++;
//
//                }
//
//            }
//            System.out.println(voewls);
//            System.out.println(consononts);
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            int num = 28;
//            if (isPerfect(num)){
//                System.out.println("yes");
//            }else{
//                System.out.println("No");
//            }
//        }
//        public static  boolean isPerfect(int x){
//            int total = 0;
//            for (int i = 1; i < x; i++) {
//                if (x % i == 0){
//                    total += i;
//
//                }
//
//            }
//            return x == total;
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            int fact = 1;
//            int num = 5;
//            for (int i = 1; i <= num; i++) {
//                fact *= i;
//            }
//            System.out.println(fact);
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            int num = 22;
//            int original = num;
//            int rev = 0;
//            for(; num != 0; num = num / 10){
//                int rem = num % 10;
//                rev = rev*10+rem;
//
//
//            }
//            if (rev == original){
//                System.out.println("Num is Palindrome");
//            }else{
//                System.out.println(" Num is Not Palindrome ");
//            }
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            int num = 58329;
//            int original = num;
//            int largest = 0;
//            int smallest = 0;
//            for(; num != 0; num = num / 10) {
//                int rem = num % 10;
//                if (rem > largest) {
//                    largest = rem;
//                }
//                smallest= original;
//                System.out.println(rem);
//                if (rem < smallest){
//                    smallest = rem;
//                }
//            }
//
//            System.out.println(original);
//            System.out.println("Largest: "+largest);
//            System.out.println("smallest: "+smallest);
//
//
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            int num = 578475793;
//            System.out.println(isGratest(num));
//            System.out.println(isSmallest(num));
//
//        }
//        public static int isGratest(int x){
//            int gratest = 0;
//            for (;x != 0; x = x/10){
//                int rem = x % 10;
//                if (rem > gratest){
//                    gratest = rem;
//                }
//            }
//            return gratest;
//        }
//        public static  int isSmallest(int x){
//            int smallest = x;
//            for(; x != 0; x= x/ 10){
//                int rem = x % 10;
//                if (rem < smallest){
//                    smallest = rem;
//                }
//            }
//            return smallest;
//        }
//
//}

//public class Rough {
//        public static void main(String[] args) {
//            int num = 57634;
//            System.out.println(isEven(num));
//            System.out.println(isOdd(num));
//
//        }public static int isEven(int x){
//            int isEvennum = 0;
//
//            for (; x != 0; x =x/10){
//                int rem =  x % 10;
//                if (rem % 2 == 0){
//                    isEvennum++;
//                }
//
//                }
//            return isEvennum;
//        }
//        public static int isOdd(int x){
//            int isOddnum = 0;
//
//            for (; x != 0; x =x/10){
//                int rem =  x % 10;
//                if (rem % 2 == 1){
//                    isOddnum++;
//                }
//
//            }
//            return isOddnum;
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//            int num = 56745;
//            System.out.println(isCount(num));
//
//        }public static int  isCount(int x) {
//               int count = 0;
//            for (; x != 0; x = x / 10) {
//                int rem = x % 10;
//                count++;
//
//            }
//            return count;
//        }
//}


//public class Rough {
//        public static void main(String[] args) {
//            int num = 144;
//            // System.out.println(isStrongNum(num)+" strong number");
//
//            if (isStrongNum(num) == true){
//                System.out.println("Krishnamurthy number");
//            }else {
//                System.out.println("Not Krishnamurthy number");
//            }
//
//        }public static  boolean isStrongNum(int x) {
//            int original = x;
//            int total = 0;
//            for (; x != 0;x = x/10 ) {
//                int rem = x % 10;
//                total +=factorial(rem);
//            }
//
//                if (total == original){
//                 return true;
//                 }else {
//                    return false;
//                }
//                  }
//        public static int factorial(int x){
//            int fact = 1;
//            for (int i = 1; i <= x; i++) {
//                fact *= i;
//            }
//            return fact;
//        }
//}
//public class Rough {
//        public static void main(String[] args) {
//           int num  = 1124;
//            System.out.println(spy(num));
//
//        }
//
//        public static boolean spy(int x) {
//            if (isAdd(x) == isMul(x)){
//                return true;
//            }else {
//                return false;
//            }
//        }
//
//        public static int isAdd(int x) {
//            int total = 0;
//            for (; x != 0; x = x / 10) {
//                int rem = x % 10;
//                total += rem;
//
//            }
//            return total;
//        }
//
//        public static int isMul(int x) {
//            int total = 1;
//            for (; x != 0; x = x / 10) {
//                int rem = x % 10;
//                total *= rem;
//
//            }
//            return total;
//        }
//    }
///// Neon
//public class Rough {
//    public static void main(String[] args) {
//        System.out.println(Neon(9));
//
//    }
//    public static boolean Neon(int x){
//        int original = x;
//        x= x *x;
//
//        int total = 0;
//        for (; x != 0; x = x/10){
//            int rem = x % 10;
//            total +=rem;
//
//        }
//
//  if (original==total){
//      return true;
//  }else {
//      return false;
//  }
//    }
//
//
//
//}
    /// my own Automorphic Number;
//public class Rough {
//    public static void main(String[] args) {
//
//        int num = 76;
//        if (isAutomorphic(num) == num){
//            System.out.println(num+" it is Automorphic");
//        }else {
//            System.out.println(num+" number is not Automorphic");
//        }
//
//    }
//
//    public static  int isAutomorphic(int x) {
//int original = x;
//int empty = 0;
//int rem = 0;
//        empty = x * x;
//        System.out.println(empty);
//        if (empty < 100){
//            rem  = x % 10;
//        }else if (empty < 1000){
//            rem = x % 10;
//        }else if (empty < 10000){
//            rem = x % 1000;
//        }else if (empty < 100000) {
//            rem = x % 10000;
//        }else if (empty < 1000000) {
//            rem = x % 100000;
//        }
//
//        return rem;
//    }
//
//}
/// Chat Gpt Automorphic
//public class Rough {
//    public static void main(String[] args) {
//        int num = 76;
//        if (isAutomorphic(num)) {
//            System.out.println(num + " is an Automorphic number");
//        } else {
//            System.out.println(num + " is not an Automorphic number");
//        }
//    }
//
//    public static boolean isAutomorphic(int x) {
//        int square = x * x;
//
//        // find power of 10 based on number of digits
//        int digits = 0;
//        int temp = x;
//        while (temp > 0) {
//            digits++;
//            temp /= 10;
//        }
//
//        int lastDigits = square % (int)Math.pow(10, digits);
//
//        return (lastDigits == x);
//    }
//}
///  Harshad Number (Niven)
//public class Rough {
//    public static void main(String[] args) {
//        System.out.println(isNivan(18));
//
//    }
//    public static boolean isNivan(int x){
//        int original = x;
//        int count = 0;
//        for (; x != 0; x = x/10){
//            int rem = x % 10;
//            count += rem;
//
//        }
//        if (original % count == 0){
//            return true;
//        }else {
//            return false;
//        }
//    }
//
//}
//public class Rough {
//    public static void main(String[] args) {
//        int num = 2025;
//        System.out.println(digit(num));
//        String str = String.valueOf(num);
//        System.out.println(str.length());
//        for (int i = 1; i <str.length()/2 ; i++) {
//            System.out.println(str);
//
//        }
//
//
//    }
//    public static int digit(int x){
//        int count = 0;
//        for (; x != 0; x = x/10){
//            int rem = x % 10;
//            count++;
//        }
//        if (count % 2 == 0){
//            System.out.println();
//        }
//        return count;
//    }
//}
///  TECH NUMBER
//public class Rough {
//    public static void main(String[] args) {
//        int num = 2025;
//        if (isTech(num)) {
//            System.out.println(num + " is a Tech Number");
//        } else {
//            System.out.println(num + " is NOT a Tech Number");
//        }
//    }
//
//    public static boolean isTech(int x) {
//        // Count number of digits
//        int count = 0, temp = x;
//        while (temp != 0) {
//            count++;
//            temp /= 10;
//        }
//
//        // Must have even number of digits
//        if (count % 2 != 0) {
//            return false;
//        }
//
//        // Find divider (like 10^(count/2))
//        int div = 1;
//        for (int i = 1; i <= count / 2; i++) {
//            div *= 10;
//        }
//
//        // Split number into two halves
//        int firstHalf = x / div;
//        int secondHalf = x % div;
//
//        // Check the condition (sum of halves)^2 = original
//        int sum = firstHalf + secondHalf;
//        return (sum * sum) == x;
//    }
//}
























//public class Rough {
//        public static void main(String[] args) {
////            int x = 5;
////            double y = 2.5;
////            double c = x + y;
////            System.out.println(c);
//            int x = 10/0;
//            System.out.println(x);
//        }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Test t = new Test();
//        t.show(5,6);
//
//    }
//    public static class Test{
//        void show (int a ,int b){}
//        void show (double a, double b){}
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        System.out.println(add(3,4));
//
//    }
//    public static int add(int a, int b){
//        return a + b;
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int num =16;
//        int num2 = 66;
//        int lcm = 0;
//        for (int i = 1; ; i++) {
//            if (i % num == 0 && i % num2 == 0){
//                System.out.println(i);
//                lcm = i;
//                break;
//            }
//
//        }
//        System.out.println(lcm);
//
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int num1 = 17;
//        int num2 = 19;
//        int c = 12%18;
//        System.out.println(c);
//
//        int gcd = findGCD(num1, num2);
//        System.out.println(gcd);
//        int lcm = (num1 * num2) / gcd;
//
//        System.out.println("LCM = " + lcm);
//    }
//
//    // Function to find GCD
//    public static int findGCD(int a, int b) {
//        while (b != 0) {
//            int temp = b;
//            b = a % b;
//            a = temp;
//        }
//        return a;
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//       // System.out.println(Disarium(125));
//        int num = 135;
//        if (Disarium(num) == true){
//            System.out.println(num+" Is  Disarium Number");
//        }else{
//            System.out.println(num+" Is Not  Disarium Number");
//        }
//
//    }
//    public static boolean Disarium(int x){
//        int num = x;
//        int rev = 0;
//        int original = 0;
//        double math = 0;
//        int component = 1;
//
//        for (; x != 0; x = x/10){
//            int rem = x % 10;
//            rev = rev * 10 + rem;
//        }
//       // System.out.println(rev);
//
//        for (; rev != 0; rev = rev/10){
//         int rem = rev % 10;
//         math = Math.pow(rem,component);
//         original += math;
//         component++;
//
//        }
//    if (num == original){
//        return true;
//    }else {
//        return false;
//    }
//
//    }
//}

//public class Rough {
//    public static void main(String[] args) {
//        int a = 0;
//        int b = 1;
//        System.out.println(a);
//        for (int i = 1; i <= 10 ; i=i+2) {
//            int next = a + b;
//            System.out.println(next);
//            a = b;
//            b = next;
//
//
//
//        }
//    }
//}
 /// Write a Java Program to check whether a number is Happy Number Or NOT
//public class Rough {
//     public static void main(String[] args) {
//         int ok = isHappy(97);
//         //System.out.println(isHappy(20));
//         if (ok == 1){
//             System.out.println("Happy Number ");
//         }else{
//             System.out.println("Not Happy Number");
//         }
//
//     }
//
//     //int x = 19
//     public static int isHappy(int x) {
//         int square = 0;
//         int temp = 0;
//         int sum = 0;
//
//
//         for (int i = 1 ; i <=10 ;i++) {
//         //  System.out.println(x+" hh");
//             for (; x != 0; x = x / 10) {
//                 //System.out.println(x);
//                 int rem = x % 10;
//                 square = rem * rem;
//                 sum += square;
//                 temp = sum;
//                 ;
//                 //System.out.println(sum);
//             }
//             sum = 0;
//
//
//             //System.out.println("yy "+sum);
//             if (temp == 1) {
//                 return temp;
//             }else{
//                // System.out.println("It is sum value go to up "+sum);
//             x = temp;
//                // System.out.println("ata sum kiti "+sum);
//                 //System.out.println("it is x value got to upper: "+x);
//             }
//
//
//
//     }
////         x = sum;
////         System.out.println(x);
//         return sum;
//     }
//
// }
///  Nivan Number;
//public class Rough {
//    public static void main(String[] args) {
//        int num = 22;
//
//        System.out.println(Nivan(num));
//
//    }
//    public static  boolean Nivan(int x){
//        int sum = 0;
//        int original = x;
//        for (; x != 0; x=x/10){
//            int rem = x % 10;
//            sum += rem;
//        }
//        if (original % sum == 0){
//            return true;
//        }else {
//            return false;
//        }
//    }
//
//}
/// Duck Number
//public class Rough {
//    public static void main(String[] args) {
//       int num = 0123;
//        if (isDuck(num) == true){
//            System.out.println("Duck Number");
//        }else{
//            System.out.println("Not Duck Number");
//        }
//    }
//    public static boolean isDuck(int x){
//        int rev = 0;
//        for (;x !=0; x= x/10){
//            int rem = x % 10;
//            if (rem == 0){
//                return true;
//            }
//           // rev = rev * 10 + rem;
//        }
//        return false;
//    }
//
//}
/// Kaprekar Number
///
//public class Rough {
//    public static void main(String[] args) {
//        if (isKaprekar(2025)){
//            System.out.println("Yes");
//        }else {
//            System.out.println("No");
//        }
//
//    }
//    public static boolean isKaprekar(int x){
//        int count = 0,temp = x;
//        while (temp != 0){
//            count++;
//            temp /= 10;
//
//            if (count != 0){
//                return false;
//            }
//
//            int div = 1;
//            for (int i = 1; i <= count/2; i++) {
//                div *= 10;
//            }
//            int firstHalf = x/div;
//            int secondHalf = x % div;
//
//
//            int sum = firstHalf + secondHalf;
//            return (sum * sum) == x;
//        }
////        return true;
////    }
////}
//public class Rough {
//    public static void main(String[] args) {
//        int num = 2025;
//        if (isKaprekar(num)) {
//            System.out.println(num + " is Kaprekar Number");
//        } else {
//            System.out.println(num + " is NOT Kaprekar Number");
//        }
//    }
//
//    public static boolean isKaprekar(int x) {
//        if (x == 1) return true;    // 1 is Kaprekar
//
//        int sq = x * x;
//        int div = 1;
//
//        while (div <= sq) {
//            int left = sq / div;
//            int right = sq % div;
//
//            // both parts must be > 0
//            if (right > 0 && (left + right) == x) {
//                return true;
//            }
//
//            div *= 10;
//        }
//
//        return false;
//    }
//}
///  Leet code problem Leet Code Problem
//class Solution {
//    public int searchInsert(int[] nums, int target) {
//        int org = target;
//        for (int i = 0; i <= nums.length - 1; i++) {
//            if (nums[i] > target) {
//                nums[i] = target;
//                  break;
//            }else{
//                nums[nums.length] = target;
//            }
//        }
//        for (int i = 1; i <nums.length ; i++) {
//            if (nums[i] == target){
//                target = i;
//            }
//        }
//
//        return target;
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Solution s1 = new Solution();
//        int nums[] = new int[5];
//        nums[0] = 1;
//        nums[1] = 3;
//        nums[2] = 5;
//        nums[3] = 6;
//        //int nums[] = {1,3,5,6};
//        s1.searchInsert(nums,2);
//
//        for (int i = 0; i < nums.length; i++) {
//            System.out.println(nums[i]);
//
//        }
//        System.out.println(s1.searchInsert(nums,5));
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        System.out.println(isAsolute(-45)+" Its Absolute");
//
//    }
//    public static int isAsolute(int x){
//        return x = Math.abs(x);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        try {
//            int[] arr = {12, 34, 56, 45, 33, 21};
//            for (int i = arr.length ; i >= 0; i--) {
//                System.out.println(arr[i]);
//
//            }
//        } catch (Exception e) {
//            System.out.println("Error ala");
//        }
//    }
//}
/// *********  Smith Number  ***********

//public class Rough {
//    public static void main(String[] args) {
//      int num = 27;
//        System.out.println("Prime Numbers "+isPrime(16));
//
//        if (isSmith(num) == true){
//            System.out.println("Smith Number");
//        }else {
//            System.out.println("Not Smith Number");
//        }
//
//    }
//
/// number saglayt adhi kiti ne divide hoto te kadl
//    public static  boolean  isSmith(int x){
//        int num = x;
//        int main = x;
//        for (int i = 2; i < x; i++) {
//            if (x % i == 0){
//                x = i;
//                break;
//            }
//
//
//
//        }
//// number chy digit chi berij keli
//        int numberCount = 0;
//        for (;main != 0; main = main/10){
//            int rem = main % 10;
//            numberCount += rem;
//        }
//
//
//// tyache prime factor kadle
//        int primeFactor = num/x;
//       // System.out.println(primeFactor+" primeFactor");
//       // System.out.println(x+" x");
//
//
//        //sum of digit
//        int count = 0;
//for (; x !=0; x = x/10){
//    int rem = x % 10;
//    count += rem;
//}
//
////sum of another digit
//int count1 = 0;
//      for(; primeFactor  != 0 ; primeFactor = primeFactor/10){
//          int rem = primeFactor %10;
//          count1 += rem;
//      }
//         int sum = count + count1;
//        //System.out.println(sum+" sum");
//        //System.out.println(numberCount+" numbercount");
//
//
//// check the number is Smith or not
//
//        if (sum == numberCount)
//            return true;
//        else {
//            return false;
//        }
//
//
//    }
//    public static boolean isPrime(int x){
//        if (x <= 1){
//            return false;
//        }else {
//        for (int i = 2; i < x; i++) {
//            if (x % i == 0)
//                return false;
//        }
//        }
//        return true;
//    }
//}
//
//
//public class Rough {
//    public static void main(String[] args) {
//        String s = "Hello World  I am  a Java Developer";
//
//        String[] sentence = s.split("");
// s.toLowerCase();
//        //sort the words
//        java.util.Arrays.sort(sentence);
//
//        for (int i = 0; i < sentence.length; i++) {
//            System.out.print(sentence[i] + " ");
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//
//        String sentence = "hello World I am A Java Developer";
//
//
//        // Convert sentence into words
//        String[] words = sentence.toLowerCase().split(" ");
//
//        // Sort the words
//        java.util.Arrays.sort(words);
//
//        // Print sorted words using normal loop
//        for (int i = 0; i < words.length; i++) {
//            System.out.print(words[i]+" ");
//        }
//    }
//}
//public class ReverseSentence {
//    public static void main(String[] args) {
//
//        String sentence = "Java is a powerful language";
//
//        // Split into words
//        String[] words = sentence.split(" ");
//
//        System.out.println("Reversed sentence:");
//
//        // Print in reverse order
//        for (int i = words.length - 1; i >= 0; i--) {
//            System.out.print(words[i] + " ");
//        }
//    }
//}
///  my personal program to print a se
//public class Rough {
//    public static void main(String[] args) {
//        String s1 = "welcome hello world  i am a java developer";
//        String s2 = "";
//        for (int i = s1.length()-1; i >= 0 ; i--) {
//           char ch =  s1.charAt(i);
//           s2 += ch;
//        }
//        System.out.println(s2);
//    }
// }
//public class Rough {
//    public static void main(String[] args) {
//        String str = "tushar";
//        System.out.println(str.length());
//    }
//}

//public class Rough {
//
//    public static void main(String[] args) {
//        int c = 23;
//        int d = 67;
//int a = c + d;
//        System.out.println(a);
//
//    }
//}





//public class Rough {
//    public static void main(String[] args) {
//
//        try {
//
//
//            Scanner in = new Scanner(System.in);
//            System.out.println("Enter A Amount: ");
//            int num = in.nextInt();
//
//
//            if (num <= 0) {
//                System.out.println("Invalid Amount");
//            } else if (num >= 1000) {
//                System.out.println("Amount is Grater Than 1000 is Not Valid " +
//                        " Payment Failed.....");
//            } else {
//                double pulse = 12.5;
//                double overall = pulse * num;
//
//                System.out.println("******** TOTAL AMOUNT " + num + " Rs *********");
//                System.out.println("******** YOU RECEIVED WATER  " + Math.round(overall) + " LITER *********");
//
//            }
//
//        } catch (Exception e) {
//            System.out.println("Please Re-Process");
//        } finally {
//            System.out.println(" ***** Thank You *****");
//        }
//
//
//    }
//}
//
///  Prime prime Number.
//public class Rough {
//    public static void main(String[] args) {
//        int x = 6;
//        if (isPrime(x) == true){
//            System.out.println("Prime Number");
//        }else{
//            System.out.println("Not Prime ");
//        }
//
//    }
//    public static boolean isPrime(int x){
//        if (x <= 1){
//            return  false;
//        }else {
//            for (int i = 2; i < x ; i++) {
//                if (x % i == 0){
//                    return false;
//                }
//
//            }
//        }
//        return true;
//    }
//
//}
//public class Rough {
//    public static void main(String[] args) {
//        int[] arr = {12,32,43,13,9,55};
//
//
//
//        for (int i = 0; i <arr.length  ; i++) {
//            for (int j = i + 1; j < arr.length  ; j++) {
//                if (arr[i] > arr[j]){
//                    int temp = arr[i];
//                    arr[i] = arr[j];
//                    arr[j] = temp;
//                }
//            }
//        }
//        for (int j = 0; j < arr.length; j++) {
//            System.out.println(arr[j]);
//        }
//    }
//}

//public class Rough {
//    public static void main(String[] args) {
//        int num = 121;
//        int original = num;
//        int rev = 0;
//
//        for (; num != 0; num = num / 10){
//            int rem = num % 10;
//            rev = rev * 10 + rem;
//        }
//        if (original == rev){
//            System.out.println("Palindrome");
//        }else{
//            System.out.println("Not Palindrome");
//        }
//    }
//}

//public class Rough {
//    public static void main(String[] args) {
//        ArrayList<Integer> arrayList = new ArrayList<>(25);
//        arrayList.add(23);arrayList.add(2);arrayList.add(55);arrayList.add(34);arrayList.add(11);arrayList.add(12);
//        System.out.println(arrayList);
//        System.out.println(arrayList.reversed());
//        System.out.println(arrayList.sort(););
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        System.out.println(isAdd(3,4));
//        isAdd1 isA = new isAdd1();
//
//    }
//    public static int isAdd(int a ,int b){
//        return a + b;
//    }
//    public static class isAdd1{
//        int a;
//        int b;
//        int c = a * b;
//    }
//
//}
//public class Rough {
//    public static void main(String[] args) {
//        try {
//            Scanner i = new Scanner(System.in);
//            System.out.println("Enter A Number: ");
//            int num = i.nextInt();
//            if (num <= 0) {
//                System.out.println("Please Enter Correct Number");
//            } else if (num % 2 == 0) {
//                System.out.println("Even Number");
//            } else {
//                System.out.println("odd Number");
//            }
//        } catch (Exception e) {
//            System.out.println("It is Exception");
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        System.out.println(args[0]);  // prints first argument
//    }
//}
//
//public class Rough {
//    public static void main(String[] args) {
//        int num1 = 15;
//        int num2 = 15;
//
//        if (num1 == num2){
//            System.out.println("True");
//        }else{
//            System.out.println("False");
//        }
//
//Integer num3 = 15;
//        Integer nu4 = 15;
//        if (num3.equals(nu4)){
//            System.out.println("true");
//        }else {
//            System.out.println("False");
//        }
//    }
//}
///  University Program JAVA (inExam 2025 - Tushar Chnadrkant Joshi)
//public  class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//
//        System.out.println("please enter a array size: ");
//        int num = input.nextInt();
//
//        int arr[] = new int[num];
//
//        for (int i = 0; i < num; i++) {
//            System.out.println("enter a "+ i+" value");
//            int value = input.nextInt();
//            arr[i] = value;
//        }
//
//        for (int i = 0; i < arr.length; i++) {
//            System.out.print(arr[i]+" ");
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        String s1 = "world";
//
//        int vowels = 0;
//        int cons = 0;
//        for (int i = 0; i < s1.length(); i++) {
//            char ch = s1.charAt(i);
//            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
//                vowels++;
//            }else {
//                cons++;
//            }
//        }
//        System.out.println(vowels);
//        System.out.println(cons);
//    }
//
//public class Rough {
//    public static void main(String[] args) {
//        int  ch = '$' + 1;
//        System.out.println(ch);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        for(int i = 1; i <= 3; i++) {
//            for(int j = 1; j <= 2; j++) {
//                System.out.println("*");
//            }
//        }
//    }
//}
/// is the program to find odd even numbers as multiple type
/// 1) using dividedrtion
/// 2) using module
/// 3) using bit manipulation
//public class Rough {
//    public static void main(String[] args) {
//        Scanner i = new Scanner(System.in);
//        System.out.println("Please Enter a number: ");
//        int n = i.nextInt();
//
//        if ((n / 2) * 2 == n) {
//            System.out.println("Even Number");
//        }else{
//            System.out.println("Odd Number");
//        }
//
//        if (n % 2 == 0){
//            System.out.println("Even Number");
//        }else{
//            System.out.println("Odd Number");
//        }
//        if ((n & 1) == 0){
//            System.out.println("Even Number");
//        }else {
//            System.out.println("Odd Number");
//        }
//
//
//    }
//}
//
//public class Rough {
//    public static void main(String[] args) {
//        int arr[] = {1,2,3,4,5,6,7,8,9,10};
//        int[] arr1 = new int[2];
//        int count = 0;
//        int temp = 0;
//        /// System.out.println(isPrime(2));
//
//        for (int i = 0; i < arr.length; i++) {
//            if (isPrime(arr[i]) == true){
//               // System.out.println(arr[i]);
//                //count++;
//                temp = arr[i];
//
//            }
//
//           // System.out.println(temp);
//            for (int j = 0; j < arr1.length; j++) {
//                arr1[j] = temp;
//                System.out.println(arr1[j]);
//            }
//
//
//        }
////        for (int i = 0; i < arr1.length; i++) {
////            System.out.println(arr1[i]);
////        }
//
//
//
//    }
//    public static boolean isPrime(int x){
//
//        if (x <= 1){
//            return false;
//        }else {
//            for (int i = 2; i < x ; i++) {
//                if (x % i == 0){
//                    return false;
//                }
//            }
//        }
//        return true;
//    }
//}

///  50 program practice to build logic
///  1) Reverse number
//public class Rough {
//    public static void main(String[] args) {
//        int num = 793;
//        int rev = 0;
//        for (; num != 0; num = num/ 10){
//            int rem = num % 10;
//            rev = rev * 10 + rem;
//        }
//        System.out.println(rev);
//    }
//}
/// 2) check Palindrome Number
//public class Rough {
//    public static void main(String[] args) {
//        int num = 121;
//        int original = num;
//        int rev = 0;
//        for (; num != 0; num = num/ 10){
//            int rem = num % 10;
//            rev = rev * 10 + rem;
//        }
//        System.out.println(rev);
//        if (original == rev){
//            System.out.println("Palindrome Number");
//        }else{
//            System.out.println("Not Palindrome");
//        }
//    }
//}
/// 3)Prime Number
//public class Rough {
//    public static void main(String[] args) {
//        int num = 6;
//
//        if (isPrime(num) == true){
//            System.out.println("Prime Number");
//        }else{
//            System.out.println("Not Prime");
//        }
//    }
//
//    public static boolean isPrime(int x) {
//        if (x <= 0) {
//            return false;
//        } else {
//            for (int i = 2; i < x; i++) {
//                if (x % i == 0) {
//                    return false;
//                }
//            }
//        }
//        return true;
//    }
//
//}
/// 4) Prime Number find between 1 to 100
//public class Rough {
//    public static void main(String[] args) {
//        int count = 0;
//        for (int i = 1; i <= 100 ; i++) {
//            if (isPrime(i) == true){
//                count++;
//                System.out.println(i);
//            }
//        }
//        System.out.println(count+" Overall Prime Numbers");
//    }
//    public static boolean isPrime(int x) {
//        if (x <= 1) {
//            return false;
//        } else {
//            for (int i = 2; i < x; i++) {
//                if (x % i == 0) {
//                    return false;
//                }
//            }
//        }
//        return true;
//    }
//}
///  5) Check Armstrong Number
//public class Rough {
//    public static void main(String[] args) {
//        if (isArm(153) == true){
//            System.out.println("Armstrong Number");
//        }else{
//            System.out.println("Not Armstrong");
//        }
//
//    }
//    public static boolean isArm(int x){
//        int square = 0;
//        int original = x;
//        for (; x != 0; x = x/10){
//            int rem = x % 10;
//            square += rem * rem * rem;
//        }
//        if (square == original){
//            return true;
//        }else {
//            return false;
//        }
//    }
//}
/// 6)Print Armstrong numbers between 1 and 500
//
//public  class Rough {
//    public static void main(String[] args) {
//        for (int i = 1; i <= 500 ; i++) {
//            if (isArm(i) == true){
//                System.out.println(i+" Armstrong Number");
//            }
//
//        }
//    }
//    public static boolean isArm(int x){
//        int square = 0;
//        int original = x;
//        for (; x != 0; x = x/10){
//            int rem = x % 10;
//            square += rem * rem * rem;
//        }
//        if (square == original){
//            return true;
//        }else {
//            return false;
//        }
//    }
//}
///  7)find a factorial of a number
//public class Rough {
//    public static void main(String[] args) {
//        int temp = 1;
//        int num = 5;
//        for (int i = 1; i <= num; i++) {
//            temp *= i;
//        }
//        System.out.println(temp);
//    }
//}
///   8. Fibonacci series using loop
//public class Rough {
//    public static void main(String[] args) {
//        int num = 10;
//        int a = 0;
//        int b = 1;
//        for (int i = 1; i <= num; i++) {
//            int temp = a + b;
//            System.out.println(a);
//            a = b;
//            b = temp;
//
//
//        }
//    }
//}
/// 10. Find sum of digits of a number = done
/// 11. Count number of digits in a number = done
//public class Rough {
//    public static void main(String[] args) {
//        int number = 1234;
//        int count = 0;
//        int numvount = 0;
//        for (; number != 0; number = number / 10){
//            int rem = number % 10;
//            numvount++;
//            count += rem;
//        }
//        System.out.println(count);
//        System.out.println(numvount);
//    }
//}
/// Find largest of three numbers
//public class Rough {
//    public static void main(String[] args) {
//int num1 = 5;
//int num2 = 6;
//int num3 = 7;
//if (num1 > num2 && num1 > num3){
//    System.out.println(num1);
//} else if (num2 > num3 && num2 > num1) {
//    System.out.println(num2);
//}else {
//    System.out.println(num3);
//}
//
//int max = Math.max(num1,Math.max(num2,num3));
//        System.out.println(max);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//        System.out.println("How Many number you will compare : ");
//        int num = input.nextInt();
//        int temp = 0;
//        for (int i = 1; i <= num ; i++) {
//            System.out.println("Print "+ i + " Number");
//            int numbers = input.nextInt();
//             if (temp < numbers){
//              temp  =   numbers;
//             }
//
//        }
//        System.out.println("Gratest Number "+ temp);
//    }
//}
///13. Swap two numbers without using third variable = all ok oll good all done
/// 14. Check even or odd number
//public class Rough {
//    public static void main(String[] args) {
//        int n1 = 12;
//        int n2 = 25;
//        n1 = n1 + n2;
//        n2 = n1 -n2;
//        n1 = n1 - n2;
//        System.out.println(n1);
//        System.out.println(n2);
//
//        int num = 21;
//        if (num % 2 == 0){
//            System.out.println("Even Number");
//        }else {
//            System.out.println("Odd Number");
//        }
//    }
//}
/// 16 Leap Year
//public class Rough {
//    public static void main(String[] args) {
//        int year = 2020;
//        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)){
//            System.out.println("Leap Year");
//        }else {
//            System.out.println("Not Leap Year");
//        }
//    }
//}
///  17) print the string reverse also palindrome
//public class Rough {
//    public static void main(String[] args) {
//        String s1 = "madam";
//        String s2 ="";
//s1= s1.toLowerCase()
//;        for (int i = s1.length() -1 ; i >= 0 ; i--) {
//            char ch = s1.charAt(i);
//            s2 = s2 + ch;
//
//        }
//        System.out.println(s2);
//if (s1.equals(s2)){
//    System.out.println("Palindrome");
//}else{
//    System.out.println("Not Palindrome");
//}
//    }
//}
///  50 linked list
//public class Rough {
//    public static void main(String[] args) {
//        List<Integer> list = new ArrayList<>(10);
//
//
//        list.add(19);
//        list.add(145);
//        list.add(5);
//        list.add(1);
//        list.add(22);
//        list.add(33);
//        list.add(22);
//        list.add(85);
//        list.add(112);
//        System.out.println(list.reversed());
//        System.out.println(list.lastIndexOf(list));
//
//
//    }
//}
/// element is found in the array is yes or not
//public class Rough {
//    public static void main(String[] args) {
//        int arr[] ={12,34,53,22,15,56};
//        int target = 2;
//        for (int i = 0; i <arr.length ; i++) {
//            if (arr[i] == target){
//                System.out.println(target+" found in array at index "+i);
//            }
//        }
//    }
//}
/// count even and odd element in the array sum of array in the elemnt
//public class Rough {
//    public static void main(String[] args) {
//        int[] arr ={12,33,21,45,33,2,9};
//        int even = 0;
//        int odd =0;
//        int sum = 0;
//
//        for (int i = 0; i <arr.length ; i++) {
//            sum += arr[i];
//            if (arr[i] % 2 == 0){
//                even++;
//            }else {
//                odd++;
//            }
//        }
//        System.out.println("Even elemnts in the array "+even);
//        System.out.println("Odd Elements in the array "+odd);
//        System.out.println("Sum of Array Element: "+sum);
//    }
//}
/// 26. Find largest element in an array
/// 27. Find smallest element in an array
/// 28. Sort an array (without inbuilt sort)
/// 29. Find second largest element in an array
//public class Rough {
//    public static void main(String[] args) {
//        int[] arr = {12,84,21,97,45,9,17};
//        int largest = 0;
//        int smallest = arr[0];
//        int secondLargest = 0;
//        for (int i = 0; i <arr.length ; i++) {
//            if (largest < arr[i]){
//                largest = arr[i];
//            }
//        }
//        System.out.println("Largest Number in the array "+largest);
//        for (int i = 0; i < arr.length; i++) {
//            if (secondLargest < arr[i]  && arr[i] != largest){
//                secondLargest=arr[i];
//            }}
//        System.out.println("Second Largest Element In the array: "+secondLargest);
//        for (int i = 1; i < arr.length; i++) {
//            if (smallest > arr[i]){
//                smallest = arr[i];
//            }
//            System.out.println("Smallest element in the array :"+ smallest);
//
//        }
//    }
//}
/// pyramid
//public class Rough {
//    public static void main(String[] args) {
//
//        int rows = 6;
//
//        for (int i = 1; i < rows ; i++) {
//            for (int j = 1; j < rows - i ; j++) {
//                System.out.print("  ");
//            }
//            for (int j = 1; j < i ; j++) {
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//
//    }
//}
/// reverse Sentences Or Sentences 
//public class Rough {
//    public static void main(String[] args) {
//
//        String s1 = "Hello World good Morning";
//        String[] s2 = s1.split(" ");
//        for (int i = s2.length - 1; i >= 0 ; i--) {
//            System.out.print(s2[i]+" ");
//        }
//
//        String s3 = "";
//        for (int i = s1.length() - 1; i >= 0; i--) {
//            s3 = s3 + s1.charAt(i);
//
//        }
//        System.out.println(s3);
//    }
//}
public class Rough {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        int[] arr = {12,0,11,34,0,55};
        int s = arr.length - 1;

//        for (int i = 0; i < arr.length; i++) {
//            System.out.println(arr[i]);
//        }
    }
}







































//public class Rough {
//     public static void main(String[] args) {
//         int num1 = 25,num2 = 55;
//         System.out.println("Numbers Before Swapping "+num1 +" and "+num2);
//
////         int num3 = num1;
////         num1 = num2;
////         num2 = num3;
//         num1 = num1 + num2;
//         num2 = num1 - num2;
//         num1 = num2 - num1;
//         System.out.println("Numbers after Swapping "+num1 +" and "+num2);
//
//     }
//}
//
//public class Rough {
//    public static void main(String[] args) {
//        int vowels  = 0;
//        int consonants = 0;
//        String s1 = "abcdefghijklmnopqrstuvwxyz";
//
//        for (int i = 0; i <s1.length() ; i++) {
//            char ch = s1.charAt(i);
//            if (ch == 'a' || ch == 'e'|| ch == 'i' || ch == 'o' || ch  == 'u'){
//                vowels++;
//            }else{
//                consonants++;
//            }
//        }
//        System.out.println("Vowels "+vowels);
//        System.out.println("Consonants "+consonants);
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//        int  c = 5;
//        if (c == c){
//            System.out.println(c);
//        }
//    }
//}

//public  class Rough {
//    public static void main(String[] args) {
//        int count = 0;
//        int[] arr ={12,34,21,33,21,45,88};
//        for (int i = 0; i < arr.length; i++) {
//            count += arr[i];
//        }
//        System.out.println("Sum Of All Integers IN the Array: "+count);
//    }
//}

//public class Rough {
//    public static void main(String[] args) {
//        Student s = new Student();
//        s.id = 12;
//        s.name = "onkar";
//        s.address = "pune";
//        System.out.println(s);
//
//
//    }
//    public  static class Student{
//        private String name;
//        private int id;
//        private String address;
//
//        public String getAddress() {
//            return address;
//        }
//
//        public void setAddress(String address) {
//            this.address = address;
//        }
//
//        public int getId() {
//            return id;
//        }
//
//        public void setId(int id) {
//            this.id = id;
//        }
//
//        public String getName() {
//            return name;
//        }
//
//        public void setName(String name) {
//            this.name = name;
//        }
//    }
//}
//public class Rough {
//    public static void main(String[] args) {
//Scanner input = new Scanner(System.in);
//        int[] login = new int[100];
//        login[1] = 24;
//        login[4] = 24;
//        login[7] = 24;
//        login[6] = 24;
//        login[9] = 24;
//        login[14] = 24;
//        login[10] = 24;
//
//        System.out.println("Press 1 for LogIn & Press 2 For SignUp");
//        int num = input.nextInt();
//      if ( num > 2 || num  < 1){
//          System.out.println("Sorry Wrong Number");
//      }else if (num == 1){
//          System.out.println("Login");
//          System.out.println("Please enter a number: ");
//          int n = input.nextInt();
//          for (int i = 0; i < login.length; i++) {
//              login[i] = n;
//          }
//
//      }else {
//          System.out.println("Signup");
//          System.out.println("Please enter a number: ");
//          int n1 = input.nextInt();
//          for (int i = 0; i <login.length; i++) {
//              if (login[i] == n1){
//                  System.out.println("Number is already define please enter another number");
//                  break;
//              }else {
//                  login[45] = n1;
//              }
//          }
//      }
//
//
//
//    }
//}

























