package StringsExercise;

import java.util.Map;
import java.util.stream.Collectors;

public class SortCharsFrequency {
    public static void main(String[] args) {
        String s="geeksforgeeks";
        Map<Character, Long> freqMap = s.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        System.out.println(freqMap);

        String collect = s.chars().mapToObj(c -> (char) c).sorted((a, b) -> {
            int freqCompare = freqMap.get(b).compareTo(freqMap.get(a));
            return freqCompare != 0 ? freqCompare : a.compareTo(b);
        }).map(String::valueOf).collect(Collectors.joining());

        System.out.println(collect);

    }
}
