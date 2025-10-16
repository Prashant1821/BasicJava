package JAVA8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class TerminalMethods {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 9);
        //min()
        Optional<Integer> min = list.stream().min((a,b)->a-b);
        System.out.println(min.get());

        Optional<Integer> min2 = list.stream().min(Comparator.comparing(Integer::valueOf));
        System.out.println(min2.get());

        //max()
        Optional<Integer> max = list.stream().max((a, b) -> a.compareTo(b));//Comparator is functional interface
        System.out.println(max.get());


        System.out.println("Array Below:");
        //toArray()
        Integer[] listArray = list.stream().toArray(Integer[]::new);
        for (Object a:listArray) {
            System.out.println(a);
        }
    }
}
