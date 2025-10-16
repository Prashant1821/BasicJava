package JAVA8;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class FilterDemo2 {
    public static void main(String[] args) {
        List<String> list= Arrays.asList("abcd","bcdef","wdsceds","sdsfdfdfdf","sds");
        String collect = list.stream().collect(Collectors.joining(","));
        System.out.println(collect);
        //filter the list for strings >=5 && <=8
        List<String> filteredList = list.stream().filter(i -> i.length() >= 5 && i.length() <= 8).collect(Collectors.toList());
        System.out.println(filteredList);

        String test="welcome to code decode and code decode welcome you";
        List<String> testList = Arrays.asList(test.split(" "));
        testList.stream().sorted(Comparator.comparing(String::valueOf)).limit(2).forEach(System.out::println);
        Map<String, Long> finalMap = testList.stream().collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        System.out.println(finalMap);

        List<Integer> numList = Arrays.asList(2, 4, 2, 4, 6,8,7,2);
        Map<Integer, Long> countMap = numList.stream().collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        System.out.println(countMap);


        List<Integer> intList = Arrays.asList(2, 4, 5, 6, 8);
        intList.stream().sorted(Comparator.comparing(Integer::intValue)).forEach(System.out::println);

        Map<Boolean, List<Integer>> isEven = intList.stream().collect(Collectors.partitioningBy(x -> x % 2 == 0));
        System.out.println(isEven);

        Map<Boolean, List<Integer>> evenList2 = intList.stream().collect(Collectors.groupingBy(FilterDemo2::isEven));
        System.out.println(evenList2);

        int num=5;
        boolean isPrimeNo = num > 1 && IntStream.range(2, num).noneMatch(i -> num % i == 0);
        System.out.println("is "+num+" prime:"+isPrimeNo);


        boolean b = IntStream.range(2, 5).noneMatch(e -> 5 % e == 0);
        System.out.println(b);

    }

     private static boolean isEven(int x) {
        return x%2==0;
    }
}
