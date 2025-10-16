package JAVA8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Test {
    public static void main(String[] args) {
        String s3 = "example";
        String sortedString = s3.chars()
                .mapToObj(s -> (char) s)
                .sorted((x, y) -> x.compareTo(y))
                .map(String::valueOf)
                .collect(Collectors.joining());
        System.out.println(sortedString);
        IntStream.range(2,15).forEach(num->{
            int count=0;
            if(IntStream.range(2,num).noneMatch(i->num%i==0))
                System.out.println(num);
        }
                );


        //3rd largest length string
        List<String> words= Arrays.asList("apple","banana","kiwi","cherry","mango");
        words.stream().sorted(Comparator.comparing(String::length).reversed()).skip(2).findFirst().ifPresent(System.out::println);
        words.stream().sorted((s1,s2)->(s1.length()-s2.length())*-1).skip(2).findFirst().ifPresent(System.out::println);
    }
}
