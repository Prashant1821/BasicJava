package JAVA8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class IntermediateMethods {
    public static void main(String[] args) {

        //Distinct
        List<String> vehicleList= Arrays.asList("car","bike","scooty","Bike","bus","car");

        List<String> distictVehicles = vehicleList.stream().distinct().collect(Collectors.toList());
        System.out.println("Distinct:"+distictVehicles);

        List<String> distinctVeh = vehicleList.stream().map(x -> x.toUpperCase(Locale.ROOT)).distinct().collect(Collectors.toList());
        System.out.println("Distinct vehicles Ignore cases:"+distinctVeh);


        //Count
        long count = vehicleList.stream().count();
        System.out.println("Count of list:"+count);

        //We can limit elements from a list
        vehicleList.stream().limit(3).forEach(x-> System.out.println(x));

        //sorted
        List<Integer> list=Arrays.asList(5,3,7,8,2,4,9);
        //Ascending order
        List<Integer> sortedList = list.stream().sorted().collect(Collectors.toList());
        System.out.println(sortedList);
        //Descending
        List<Integer> reverseList = list.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(reverseList);


    }
}
