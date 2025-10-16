package JAVA8;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class MapDemo {
    public static void main(String[] args) {
        List<String> list= Arrays.asList("abc","def","hijkl","xyz");

        List<String> uppercaseList = list.stream().map(i -> i.toUpperCase(Locale.ROOT)).collect(Collectors.toList());
        //in map() we pass a Function(condition) interface :Represents a function that accepts one argument and produces a result.
        System.out.println(uppercaseList);


        String str="abbccd";
        char[] chars = str.toCharArray();
        List<Character> charList=new ArrayList<>();
        for(char c:chars)
        {
            charList.add(c);
        }

        System.out.println("List:"+charList);

        List<Character> collect1 = charList.stream().sorted(Comparator.comparing(Character::valueOf)).collect(Collectors.toList());
        System.out.println(collect1);
//        Map<Character, Long> collect = charList.stream().collect(Collectors.groupingBy(x -> x, Collectors.counting()));
//        System.out.println(collect);
//
//        LinkedHashMap<Character, Long> sortedMap = collect.entrySet().stream().sorted((x, y) -> x.getValue().compareTo(y.getValue())).collect(Collectors.toMap(x -> x.getKey(), x -> x.getValue(), (x, y) -> x, LinkedHashMap::new));
//        System.out.println(sortedMap);
    }
}
