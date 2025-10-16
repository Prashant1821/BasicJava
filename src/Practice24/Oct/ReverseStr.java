package Practice24.Oct;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ReverseStr
{
    public static void main(String[] args) {
        String a="apple";
        StringBuilder sb=new StringBuilder(a);
        System.out.println(sb.reverse());

        int start=0;
        int end=a.length()-1;
        char[] chars = a.toCharArray();
        while (start<end)
        {
            char temp=chars[start];
            chars[start]=chars[end];
            chars[end]=temp;
            start++;
            end--;
        }
        System.out.println(String.valueOf(chars));

        String str2="I am java developer";
        String reverseAndPreserveSpace = reverseAndPreserveSpace(str2);
        System.out.println(reverseAndPreserveSpace);

        String string1 = "listen";
        String string2 = "silent";

        List<Character> collect = string1.chars().mapToObj(c -> (char) c).sorted(Comparator.comparing(Character::charValue)).collect(Collectors.toList());
        List<Character> collect2 = string2.chars().mapToObj(c -> (char) c).sorted(Comparator.comparing(Character::charValue)).collect(Collectors.toList());

    }

    private static String reverseAndPreserveSpace(String str2) {
        int start=0;
        int end=str2.length()-1;

        char[] chars = str2.toCharArray();

        while (start<end)
        {
            if(chars[start]==' ')
            {
                start++;
                continue;
            }
            else if(chars[end]==' ')
            {
                end --;
                continue;
            }
            char temp=chars[start];
            chars[start]=chars[end];
            chars[end]=temp;
            start++;
            end--;
        }

        return String.valueOf(chars);
    }
}
