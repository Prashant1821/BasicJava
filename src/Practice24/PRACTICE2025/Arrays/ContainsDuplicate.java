package Practice24.PRACTICE2025.Arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ContainsDuplicate {
    public static void main(String[] args) {
        int[] arr={1,2,3,1};
        System.out.println("Contains duplicate:"+containsDuplicate(arr));
        System.out.println("Contains duplicate:"+containsDuplicate2(arr));
    }

    private static boolean containsDuplicate2(int[] arr) {
        Set<Integer> set=new HashSet<>();
        return Arrays.stream(arr).anyMatch(x->!set.add(x));
    }

    private static boolean containsDuplicate(int[] arr) {
        Set<Integer> set=new HashSet<>();
        List<Integer> uniqueList = Arrays.stream(arr).mapToObj(x -> (Integer) x).filter(x -> !set.add(x)).collect(Collectors.toList());
        return uniqueList.isEmpty()?false:true;
    }
}
