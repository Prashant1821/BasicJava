package Practice24.PRACTICE2025.JAVA8;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Stream1 {
    public static void main(String[] args) {
        //List creation ways
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4,null);
        System.out.println("List1:"+list1);
        list1.set(4,5);
        List<Character> characters = Arrays.asList('a', 'b', 'c');
        System.out.println(characters);
        List<String> strings = Arrays.asList("apple", "ball", "chrome");
        System.out.println(strings);
        List<Integer> listInt = List.of(1, 2, 3, 4);
        System.out.println(listInt);
        //listInt.add(5);//throws error
        List<Character> listChar = List.of('a', 'b', 'c');
        System.out.println(listChar);
        List<String> listStr = List.of("a", "b", "c");
        System.out.println(listStr);

        //Streams
        System.out.println("================================STREAMS creation========================================");
        Stream.of(list1).forEach(System.out::println);//It'll wrap whole list and consider list as an element
        Stream.of(5,6,7,8).forEach(System.out::print);
        System.out.println("\n");
        list1.stream().forEach(System.out::print);
        System.out.println("\n");
        Arrays.stream(new int[]{1,2,3,4}).boxed().forEach(System.out::print);
        System.out.println("\n");
        Arrays.stream(new Character[]{'a','b','c','d'}).forEach(System.out::print);
        System.out.println("\n");
        Arrays.stream(new String[]{"a","b","c"}).forEach(System.out::print);
        System.out.println("\n");
        characters.stream().forEach(System.out::println);

        System.out.println("=======================================Array to list=======================================");
        char[] charArray={'z','y','x'};
        List<Character> characterList = IntStream.range(0, charArray.length).mapToObj(c -> charArray[c]).collect(Collectors.toList());
        System.out.println(characterList);

        String str="apple";
        char[] chars = str.toCharArray();
        List<Character> characterList1 = str.chars().mapToObj(c -> (char)c).collect(Collectors.toList());
        System.out.println(characterList1);

        int[] arr={3,4,5,6};
        List<int[]> ints = Arrays.asList(arr);//Not correct
        System.out.println(ints);
        List<int[]> arr1 = List.of(arr);//Not correct
        List<int[]> collect1 = Stream.of(arr).collect(Collectors.toList());//Not correct
        //Correct way
        List<Integer> collect = Arrays.stream(arr).mapToObj(i -> i).collect(Collectors.toList());
        System.out.println(collect);




    }
}
