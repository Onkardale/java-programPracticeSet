package Strings;

import java.util.StringTokenizer;

//import java.util.Scanner;
//
//public class String2 {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//
//        System.out.println("Print a String: ");
//        String s1 = input.nextLine();
//
//        StringBuilder sb = new StringBuilder(s1);
//        String reversed = sb.reverse().toString();
//
//        System.out.println("Reversed String: " + reversed);
//
//        if (s1.equals(reversed)) {
//            System.out.println("String is Palindrome");
//        } else {
//            System.out.println("String is Not Palindrome");
//        }
//    }
//}
//
//public class String2 {
//    public static void main(String[] args) {
//        StringBuilder sb = new StringBuilder("maam");
//        System.out.println(sb.reverse());
//
//        String reversed = sb.reverse().toString();
//
//        if (sb.equals(reversed)){
//            System.out.println("p");
//        }else{
//            System.out.println("n");
//        }
//    }
//}
public class String2 {
    public static void main(String[] args) {
      //  StringBuilder s1 = new StringBuilder("I am The Java Developer");
        String s1 = "I Am A Java Developer";
        //System.out.println(s1.length());
//        String[] words = s1.split(" ");
//        System.out.println("Sentences In Words Is "+words.length);

        String[] words = s1.split(" "); // split sentence into words

        System.out.print("Reversed sentence: ");
        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }
        }

    }

















