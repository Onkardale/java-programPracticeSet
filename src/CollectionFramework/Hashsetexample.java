package CollectionFramework;

import java.util.HashSet;

public class Hashsetexample {
    public static void main(String[] args) {
        HashSet<Integer> i1 = new HashSet<>();
        i1.add(10);
        i1.add(20);
        i1.add(10); // duplicate, will be ignored
        i1.add(30);
        i1.add(25);

        System.out.println(i1);
        i1.stream().sorted()
                .forEach(System.out::println);
        //System.out.println(i1.stream().sorted());

    }
}
