package StarPatterns;

import java.util.Scanner;

public class AllStars {


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print(" Print A Number you want to print table: ");
        int num = input.nextInt();
       for (int i= 1;i<=10;i++){
        System.out.println(num * i);
    }}}
//        int i = 0;
//        while(i <= num){
//            System.out.println(i);
//            i++;
//        }



//        for (int i = 0; i < num ; i++) {   *
//            for (int j = 0; j<i; j++ ){    * *
//                System.out.print(" * ");   * * *
//            }                              * * * *
//            System.out.println();          * * * * *
//        }
//
//        for (int i = 0; i < num; i++) {        * * * * *
//            for (int j = 0; j < num ; j++) {   * * * * *
//                System.out.print(" * ");       * * * * *
//                                               * * * * *
//                }
//            System.out.println();
//
//        }
        //      for (int i = 0; i < num ; i++) {           //   * * * * *
        //        for (int j = 0; j < num - i ; j++) {    //  * * * *
        //          System.out.print(" * ");             // * * *
        //    }                                        // * *
        // System.out.println();}}                  // *


//        for (int i = 0; i < num; i++) {
//            // Print spaces
//            for (int j = 0; j < num - i - 1; j++) {       *
//                System.out.print(" ");                  *   *
//            }                                          *  *  *
//            // Print stars                          *   *    *   *
//            for (int k = 0; k <= i; k++) {       *    *   *    *    *
//                System.out.print("* ");
//            }
//            System.out.println();
//        }


//        for( int i = 0; i < num; i++){
//
//            for (int j = 0; j < i;j++){
//                System.out.println();
//            }

// New Method Using Also Loop But Diifferent logic
//        for (int i = 0; i < num; i++){     *
//            for (int j= 1; j<i+1; j++){    * *
//                System.out.print(" * ");   * * *
//            }                              * * * *
//            System.out.println();          * * * * *
//        }


    //}
//}
