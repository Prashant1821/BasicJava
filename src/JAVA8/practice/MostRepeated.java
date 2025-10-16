package JAVA8.practice;

import java.util.*;
import java.util.stream.Collectors;

public class MostRepeated {
    public static void main(String[] args) {
        List<Integer> list = Arrays.asList(1, 2, 2,2, 3, 4, 4, 4, 5);
        mostRepeated(list);
    }

    private static int mostRepeated(List<Integer> list) {
        Integer key = list.stream()
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()))
                .entrySet()
                .stream()
                .max((x, y) -> x.getValue().compareTo(y.getValue()))
                .map(x->x.getKey()).get();
        System.out.println(key);
        return 0;
    }
}
