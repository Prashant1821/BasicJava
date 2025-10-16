package JAVA8.practice;

import java.util.stream.LongStream;

public class Factorial {
    public static void main(String[] args) {
        int num=5;
        factorial(num);
    }

    private static void factorial(int num) {
        long reduce = LongStream.rangeClosed(1, num)
                .reduce(1, (x, y) -> x * y);
        System.out.println(reduce);
    }
}
