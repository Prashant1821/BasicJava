package Practice24.PRACTICE2025.JAVA8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Stream3 {
    public static void main(String[] args) {
        //Find the longest string in a list of strings using Java streams
        List<String> strings = Arrays.asList("apple", "banana", "cherry", "date", "grapefruit");
        String maxLengthString = strings.stream().max(Comparator.comparing(String::length)).get();
        System.out.println("Max string:"+maxLengthString);

        //Calculate the average age of a list of Person objects using Java streams:
        List<Person> persons = Arrays.asList(
                new Person("Alice", 25),
                new Person("Bob", 30),
                new Person("Charlie", 35)
        );
        double avgAge = persons.stream().mapToInt(p -> p.getAge()).average().getAsDouble();
        System.out.println("Average age:"+avgAge);

        //Check if a list of integers contains a prime number using Java streams
        List<Integer> numbers = Arrays.asList(2, 4, 6, 8, 10, 11, 12, 13, 14, 15);
        boolean isListContainPrime = numbers.stream().anyMatch(num -> num>=1 && IntStream.range(2, num).noneMatch(i -> num % i == 0));
        System.out.println("Is list has prime:"+isListContainPrime);

        //Merge two sorted lists into a single sorted list using Java streams:
        List<Integer> list1 = Arrays.asList(1, 3, 5, 7, 9);
        List<Integer> list2 = Arrays.asList(2, 4, 6, 8, 10);
        List<Integer> mergedList = Stream.of(list1, list2).flatMap(l -> l.stream()).sorted().collect(Collectors.toList());
        //OR
        List<Integer> mergedList2 = Stream.concat(list1.stream(), list2.stream()).sorted().collect(Collectors.toList());
        System.out.println("Merged list:"+mergedList);

        //Find the intersection of two lists using Java streams:
        List<Integer> list3 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list4 = Arrays.asList(3, 4, 5, 6, 7);
        List<Integer> intersectionList = list3.stream().filter(element -> list4.contains(element)).collect(Collectors.toList());
        System.out.println("Intersection:"+intersectionList);

        //Remove duplicates from a list while preserving the order using Java streams:
        List<Integer> numbersWithDuplicates = Arrays.asList(1, 2, 3, 2, 4, 1, 5, 6, 5);
        List<Integer> uniqueList = numbersWithDuplicates.stream().distinct().collect(Collectors.toList());
        System.out.println("Unique list:"+uniqueList);

        //Given a list of transactions, find the sum of transaction amounts for each day using Java streams:
        List<Transaction> transactions = Arrays.asList(
                new Transaction("2022-01-01", 100),
                new Transaction("2022-01-01", 200),
                new Transaction("2022-01-02", 300),
                new Transaction("2022-01-02", 400),
                new Transaction("2022-01-03", 500)
        );
        Map<String, Integer> tranMap = transactions.stream().collect(Collectors.groupingBy(Transaction::getDate, Collectors.summingInt(Transaction::getAmount)));
        System.out.println("Day wise map:"+tranMap);

        //Find the kth smallest element in an array using Java streams:
        int[] array = {4, 2, 7, 1, 5, 3, 6};
        int k=3;
        int kSmallest = Arrays.stream(array).boxed().sorted().skip(k - 1).findFirst().get();
        System.out.println("K smallest:"+kSmallest);

        // Given a list of strings, find the frequency of each word using Java streams:
        List<String> words = Arrays.asList("apple", "banana", "apple", "cherry",
                "banana", "apple");
        Map<String, Long> freqMap = words.stream().collect(Collectors.groupingBy(x -> x, Collectors.counting()));
        System.out.println("Freq map:"+freqMap);

        //Implement a method to partition a list into two groups based on a predicate using Java streams:
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
        Map<Boolean, List<Integer>> partitionedLists = nums.stream().collect(Collectors.partitioningBy(num -> num % 2 == 0));
        System.out.println("Partitions:"+partitionedLists);

        //Fibonacci
        List<Integer> fiboList = Stream.iterate(new int[]{1, 1}, arr -> new int[]{arr[1], arr[0] + arr[1]}).limit(10).map(arr -> arr[0]).collect(Collectors.toList());
        System.out.println("Fibonacci:"+fiboList);

        //Factorial
        Integer factorial = Stream.iterate(1, i -> i + 1).limit(5).reduce((a, b) -> a * b).get();
        System.out.println("Factorial:"+factorial);

        //Find the median of a list of integers using Java streams:
        List<Integer> numbs = Arrays.asList(5, 2, 1, 3, 4,6);
        Double median = numbs.stream().sorted().collect(Collectors.collectingAndThen(Collectors.toList(),sortedList->{
            int mid=sortedList.size()/2;
            return sortedList.size()%2==0?(sortedList.get(mid-1)+sortedList.get(mid))/2.0:sortedList.get(mid);
        }));
        System.out.println("Median:"+median);

        //Implement a method to find all anagrams in a list of strings using Java streams:
        List<String> words2 = Arrays.asList("listen", "silent", "hello",
                "world", "night", "thing");
        Map<String, List<String>> anagramMap = words2.stream().collect(Collectors.groupingBy((str) -> {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            return String.valueOf(chars);
        }));
        System.out.println("Anagram map:"+anagramMap);

        //Given a list of strings, find the longest string using Java streams.
        List<String> stringsL = Arrays.asList("apple", "banana", "orange",
                "grape", "kiwi");
        String s = stringsL.stream().max(Comparator.comparing(String::length)).get();
        System.out.println("longest:"+s);

        //Given a list of integers, find all non duplicate integers using Java streams:
        List<Integer> numbers3 = Arrays.asList(1, 2, 3, 2, 4, 5, 6, 4, 7, 8, 9, 9);
        List<Integer> nonRepeatingList = numbers3.stream().collect(Collectors.groupingBy(x -> x, Collectors.counting())).entrySet().stream().filter(entry -> entry.getValue() == 1).map(entry -> entry.getKey()).collect(Collectors.toList());
        System.out.println("Non-duplicate list:"+nonRepeatingList);

        //Given a list of integers, find all pairs of numbers that sum up to a given target using Java streams:
        List<Integer> numbers4 = Arrays.asList(2, 4, 6, 8, 10);
        int target = 12;
        List<int[]> pairs = IntStream.range(0, numbers4.size()).boxed().flatMap(i -> IntStream.range(i + i, numbers4.size()).
                filter(j -> numbers4.get(i) + numbers4.get(j) == target)
                .mapToObj(j -> new int[]{numbers4.get(i), numbers4.get(j)})).collect(Collectors.toList());
        pairs.forEach(pair-> System.out.println(Arrays.toString(pair)));
    }
}
