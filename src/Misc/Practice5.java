package Misc;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Practice5 {

    public Object disp(Object a){
        System.out.println(a.getClass().getSimpleName());
        return a;
    }

    public static void main(String[] args) {
        List<Integer> list= Arrays.asList(1,4,3,1,6,8,6,8,6);
        Set<Integer> set=new HashSet<>();
        Set<Integer> collect = list.stream().filter(x -> !set.add(x)).collect(Collectors.toSet());
        System.out.println(collect);

        String a="welcome to code decode and code decode welcome you";
        List<String>  list1=Arrays.asList(a.split(" "));
        System.out.println(list1);
        Map<String, Long> collect1 = list1.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(collect1);
        List<Integer>  list2=Arrays.asList(1,2,3,2,3,4);
        Map<Integer, Long> collect2 = list2.stream().collect(Collectors.groupingBy(x -> x, Collectors.counting()));

        Practice5 practice5=new Practice5();
        practice5.disp("abc");


    }
}
