package JAVA8;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FLatMapDemo {
    public static void main(String[] args) {
        List<Integer> list1= Arrays.asList(1,2);
        List<Integer> list2= Arrays.asList(3,4);
        List<Integer> list3= Arrays.asList(5,6);
        List<List<Integer>> complexList=Arrays.asList(list1,list2,list3);
        System.out.println("Complex List:"+complexList);
        List<Integer> collect = complexList.stream().flatMap(i -> i.stream()).collect(Collectors.toList());
        //in flatMap we are taking individual lists and converting those to streams and finally we added the stream to our collection using collect()
        System.out.println("Complex List:"+collect);

        List<Integer> collect1 = complexList.stream().flatMap(a -> a.stream().map(n -> n + 5)).collect(Collectors.toList());
        System.out.println("Complex list add 5:"+collect1);

    }


}
