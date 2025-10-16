package Practice24;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveDuplicates {
    public static void main(String[] args) {
        String str="Good day day bye bye";
        List<String> list = Arrays.asList(str.split(" "));
        String collect = list.stream().distinct().collect(Collectors.joining(" "));
        System.out.println(collect);

        Set<String> set=new HashSet<>();
        String collect1 = list.stream().filter(s -> set.add(s)).collect(Collectors.joining(" "));
        System.out.println(collect1);

    }
}
