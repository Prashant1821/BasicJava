package Practice24.PRACTICE2025.JAVA8;

import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Stream2 {
    public static void main(String[] args) {


        int val=12;
        boolean isPrime = IntStream.range(2, val).noneMatch(i -> val % i == 0);
        System.out.println("is "+val+" prime:{}"+isPrime);

        Stream.generate(()->4).limit(5).forEach(System.out::println);//Generate is an infinite oprration

        //Iterate in stream too an infinite operation
        Stream.iterate(1,(i)->i*2).limit(5).forEach(System.out::println);

        //Reduce
        List<Integer> originalList = List.of(1, 2, 3, 4, 5);
        Integer reduced = originalList.stream().reduce((a, b) -> a + b).get();
        System.out.println("Reduced list:"+reduced);

        Stream.iterate(2,(i)->i%2==0,(i)->i*2).limit(5).forEach(System.out::println);
        //predicate checks if the number is even (i % 2 == 0), and your seed is 1 (which is odd).
        // So the stream terminates immediately—before emitting any elements. So, that means once predicate result in false then stream will stop at that element.

    }
}
