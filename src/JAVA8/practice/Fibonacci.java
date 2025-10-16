package JAVA8.practice;

import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Fibonacci {
    public static void main(String[] args) {
        fibonacci();
    }

    private static void fibonacci() {
        int limit=10;
        Stream.iterate(new int[]{0,1},
                x->new int[]{x[1],x[0]+x[1]}).limit(limit).map(x->x[0])
                .forEach(System.out::println);

        IntStream.iterate(1, x->x+2).limit(10).forEach(System.out::println);
    }
}
