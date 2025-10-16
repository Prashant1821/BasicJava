package Practice24.PRACTICE2025.JAVA8;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class OptionalTest {
    public static void main(String[] args) {
        System.out.println("======================OptionalTest================================");
        List<String> testList = List.of("Apple", "Ball", "Cat");
        String a="Apple";
        String b = null;
        String val = java.util.Optional.ofNullable(a).map(x -> x.toUpperCase(Locale.ROOT)).orElse("UNKNOWN");
        System.out.println(val);

        String flatVal = java.util.Optional.ofNullable(b).flatMap(x -> Optional.of(x.toUpperCase(Locale.ROOT))).orElse("UNKNOWN");
        System.out.println(flatVal);

        Optional<String> emptyStr = Optional.of("Ball");
        String s = emptyStr.orElse(getAppend(emptyStr));
        System.out.println("Using orElse:"+s);

        Optional<String> strTest=Optional.empty();
        String t = strTest.orElseGet(()->getAppend(strTest));
        System.out.println("Using orElseGet:"+t);

        Optional<String> strTest2=Optional.empty();
        /*String v = strTest2.orElseThrow(()->new RuntimeException("Null"));
        System.out.println("Using orElseThrow:"+v);*/

        strTest.ifPresent((x)-> System.out.println(x));
        strTest2.ifPresentOrElse(x-> System.out.println(x),()-> System.out.println("Null value"));
    }

    private static String getAppend(Optional<String> testStr) {
        System.out.println("In append method!!");
        return "xxx";
    }
}
