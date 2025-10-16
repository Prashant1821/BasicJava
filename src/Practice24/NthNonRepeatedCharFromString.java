package Practice24;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NthNonRepeatedCharFromString {
    public static void main(String[] args) {
        String str="aabccdffe";
        int charNo=3;

        char nthnrc=' ';

        char charUsingStream = nthNonRep(str, charNo);
        System.out.println("Using Stream:"+charUsingStream);

        int count=0;
        Set<Character> set=new HashSet<>();
        for (int i=0;i<str.length();i++)
        {
            boolean repeating = false;


            for (int j=i+1;j<str.length();j++)
            {
                if(set.contains(str.charAt(i)))
                    break;
                if(str.charAt(i)==str.charAt(j))
                {
                    set.add(str.charAt(i));
                    repeating = true;
                    break;
                }
            }

            if(!repeating && !set.contains(str.charAt(i)))
            {
                count++;
                if(charNo==count)
                {
                    nthnrc=str.charAt(i);
                    break;
                }
            }
        }

        System.out.println("Nth n r c:"+nthnrc);
    }

    private static char nthNonRep(String str, int charNo) {
        Character character = str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().filter(entry -> entry.getValue() == 1).map(Map.Entry::getKey).skip(charNo - 1).findFirst().orElse(' ');
        return character;
    }
}
