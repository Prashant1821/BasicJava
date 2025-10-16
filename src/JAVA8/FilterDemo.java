package JAVA8;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class FilterDemo {
    public static void main(String[] args) {
        int[] empIds = { 1, 2, 3 };


        List<Integer> list=Arrays.asList(2,5,7,4,9,5,2);
        Integer reduced = list.stream().reduce((a, b) -> a + b).get();
        System.out.println("Reduced:"+reduced);
        int sumOfUnique = list.stream().distinct().mapToInt(Integer::valueOf).sum();
        System.out.println("Unique sum:"+sumOfUnique);
        Stream.generate(Math::random)
                        .limit(5)
                                .forEach(System.out::println);

        IntStream.range(1,11).filter(x->x%2==0).forEach(System.out::println);

        Optional<Integer> first = Stream.iterate(2, e -> e * 2).findFirst();
        System.out.println(first);

        Stream.iterate(2,e->e*2)
                        .limit(4)
                                .forEach(System.out::println);
        System.out.println(list);
        List<Integer> evenList=new ArrayList<>();
        //without stream
        for (Integer i:
             list) {
            if (i%2==0)
                evenList.add(i);
        }
        System.out.println(evenList);
        //Using filter method of stream
        List<Integer> evenList2=new ArrayList<>();
        java.util.stream.Stream<Integer> stream = list.stream();//Adding collection to stream
        //now we'll perform filtering on stream
        evenList2=stream.filter(i->i%2==0).peek(System.out::println).collect(Collectors.toList());
        //filter method takes Predicate(contains condition): Its functional interface it takes one parameter as input and returns a boolean
        //based on the condition filter method will filter data from the collection
        //If we want to transfer result of filtering to some other collection so collect() is used
        System.out.println("Even using stream:"+evenList2);

        //If i want to show filtered data to console
       list.stream().filter(i->i%2==0).forEach(n-> System.out.println(n));


       String s1="Hello";
       String s2="Hello";
       String s3=new String("Hello");

        System.out.println(s1==s2);
        System.out.println(s1==s3);
        System.out.println(s1.equals(s3));

    }
}
