package StringsExercise;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Anagram {
    public static void main(String[] args) {

        String s1="letter";
        String s2="ltteer";
        boolean anagram = isAnagram(s1, s2);
        System.out.println("Strings anagram:"+anagram);
    }

    private static boolean isAnagram(String s1, String s2) {
        if(s1.length()!=s2.length())
            return false;
        String s1Sort = s1.chars().mapToObj(s -> (char) s).sorted((x, y) -> x.compareTo(y)).map(x->String.valueOf(x)).collect(Collectors.joining());
        String s2Sort = s2.chars().mapToObj(s -> (char) s).sorted((x, y) -> x.compareTo(y)).map(String::valueOf).collect(Collectors.joining());
        if(!s1Sort.equals(s2Sort))
            return false;
        return true;
    }
}
