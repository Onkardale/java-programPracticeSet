package ARRAY1DDSA;

import java.util.Scanner;

public class array1dd {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[10];
        int n = 5;
        arr[0] = 12;
        arr[1] = 32;
        arr[2] = 22;
        arr[3] = 29;
        arr[4] = 49;

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + "  ");
        }
            System.out.print("\nEnter the element You want add: ");
            int number = input.nextInt();
            System.out.print("\nEnter index  Between 1  to "+ 5 +" : ");
            int index = input.nextInt();

        for (int i = n; i >= index ; i--) {
            arr[i] = arr[i - 1];
        }
         arr[index] = number;
            number++;


        System.out.println("Array After The Insertion: ");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + "  ");
        }

        System.out.print("\nPrint The Index you want to Delete: ");
        int del = input.nextInt();
        for (int i = n; i >= index ; i--) {
            arr[i] = arr[i-1];
            arr[index] = number;
            number--;
        }
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]+ "  ");
        }

        }
    }

