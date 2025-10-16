package Practice24.PRACTICE2025.JAVA8;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterface {
    public static void main(String[] args) {
        //Predicate
        Predicate<String> strLength=(str)-> {
            if(str.length() > 0)
                return true;
            return false;
        };
        boolean strNotNull = strLength.test("Ball");
        System.out.println(strNotNull);

        //Consumer
        Consumer<String> strPrint=(str)-> System.out.println(str);
        strPrint.accept("Apple");

        //Supplier
        Supplier<String> strFetch=()->"Cat";
        String str = strFetch.get();
        System.out.println(str);

        //Function
        Function<String,Integer> length=(s)->s.length();
        Integer strLen = length.apply("Dog");
        System.out.println("Length:"+strLen);


    }
}
