package Basic;



import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.List;

public class Array {
    public static void main(String[] args) {
        // Create ArrayList (default capacity is fine)
        List<Integer> list = new ArrayList<>();

        list.add(11);
        list.add(13);
        list.add(14);
        list.add(15);
        list.add(16);
        list.add(17);
        list.add(18);
        list.add(119);
        list.add(20);
        // Print full list
        System.out.println(list);
        // Using stream to print elements one by one
        //list.stream().forEach(System.out::println);


        int[] arr= {5,4,3,2,1};
        for (int i = 0; i < arr.length ; i++) {
            System.out.println(arr[i]);

        }

        String[] arr1={"hcdh",};

        int[] arr2 =new int[5];
        arr2[0]=2;arr2[1]=6;arr2[2]=7;arr2[3]=3;arr2[4]=4;
        for (int i = 0; i < arr2.length ; i++) {
            System.out.println(arr2[i]);


        }

    }
}


//public class Array {
//    public static void main(String[] args) {
//        int[] array = new int[6];
//        array[0] = 12;
//        array[1] = 92;
//        array[2] = 82;
//        array[3] = 72;
//        array[4] = 62;
//        array[5] = 52;
//        for (int i = 0; i < 5; i++)
//            System.out.println(array[i]);
//  }
// }
//class Array{
//    public static void main(String[] args) {
//        int[] array ={1,2,3,4,5};
//        for (int i = 0; i < 5; i++) {
//            System.out.println(array[i]);
//
//        }
//    }
// }
//int[] arr ={1,2,3,4,5};
//        for (int i = 1; i <= arr; i++) {
//        System.out.println(arr);

