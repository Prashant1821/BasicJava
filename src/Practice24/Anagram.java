package Practice24;



import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


public class Anagram {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";
        char[] chars1 = str1.toCharArray();
        Arrays.sort(chars1);
        char[] chars2 = str2.toCharArray();
        Arrays.sort(chars2);
        System.out.println(chars1);
        System.out.println(chars2);
        if(String.valueOf(chars1).equals(String.valueOf(chars2)))
            System.out.println("Strings are Anagram");

        List<Character> str1Chars = str1.chars().mapToObj(c -> (char) c).collect(Collectors.toList());
        List<Character> str2Chars = str2.chars().mapToObj(c -> (char) c).collect(Collectors.toList());

        List<Character> collect = str1Chars.stream().sorted((x,y)->x.compareTo(y)).collect(Collectors.toList());
        List<Character> collect2 = str2Chars.stream().sorted(Comparator.comparing(Character::valueOf)).collect(Collectors.toList());

        boolean isAnagram=false;
        for(int i=0;i<str1.length();i++)
        {
            if(collect.get(i)==collect2.get(i))
            {
                isAnagram=true;
            }
            else
            {
                isAnagram=false;
                break;
            }
        }

        System.out.println("are strings anagram:"+isAnagram);

    }
}
