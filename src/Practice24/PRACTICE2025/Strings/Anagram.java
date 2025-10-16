package Practice24.PRACTICE2025.Strings;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.stream.Collectors;

public class Anagram {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";
        String sortedStr1 = str1.chars().mapToObj(c -> (char) c).map(String::valueOf).sorted(Comparator.comparing(String::valueOf)).collect(Collectors.joining());
        char[] chars = str2.toCharArray();
        Arrays.sort(chars);
        String sortedStr2 = new String(chars);
        if(sortedStr1.equalsIgnoreCase(sortedStr2))
        {
            System.out.println("Anagrams");
            return;
        }
        System.out.println("Not anagrams");

    }
}
