package CollectionFramework;

import java.util.ArrayList;

public class List {
    public static void main(String[] args) {
        java.util.List<Integer> list = new ArrayList<>(20);
        list.add(25);
        list.add(22);
        list.add(32);
        list.add(15);
        list.add(45);
        //list.remove(4);
     //   System.out.println(list.reversed());
     //   list.removeAll(list);
       // System.out.println(list);

        //list.stream().forEach(System.out::println);
        //list.stream().sorted().forEach(System.out::println);


        // we can access any operation using filter method
//        list.stream().filter(n -> n > 25)
//                .forEach(System.out::println);

        //Find the sum of all numbers:
//  int sum = list.stream().mapToInt(Integer:: intValue).sum();
//        System.out.println(sum);

        //list.add(1,24);  // ok

       // System.out.println(list.get(3));
      //  System.out.println(list.size());
      //  System.out.println(list.contains(25)); // true false det
// list.set(2,99);  // dilelya index var element insert hoto
      //  list.remove(2);
        //list.remove(); direk value remove
      //  list.clear();
      //  System.out.println(list.isEmpty());
//        System.out.println(list.stream().
//                sorted());

        // conversions
// list ch conversion array madhe zal
        for (Object obj : list.toArray()) {
            System.out.println(obj);
        }

        System.out.println(list);



    }
}


