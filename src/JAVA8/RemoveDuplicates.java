package JAVA8;

import java.util.*;
import java.util.stream.Collectors;

public class RemoveDuplicates {
    public static void main(String[] args) {
        List<String> list= Arrays.asList("a","a","b","c","c");
        Set<String> set=new HashSet<>();
        List<String> collect = list.stream().filter(x -> !set.add(x)).collect(Collectors.toList());
        System.out.println(collect);
        List<String> collect1 = list.stream().distinct().collect(Collectors.toList());
        System.out.println(collect1);
        List<String> list2=new ArrayList<>();
        List<String> list3=new ArrayList<>();
        for (String a:
             list) {
            if(!list2.contains(a))
                list2.add(a);
            else
                list3.add(a);
        }
        System.out.println(list3);
    }
}
