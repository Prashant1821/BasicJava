package StringsExercise;

import java.util.HashMap;
import java.util.Map;

public class IsomorphicStrings {
    public static void main(String[] args) {
        String s1="aab";
        String s2="xxy";
        boolean isomerphic = isIsomerphic(s1, s2);
        System.out.println("Are isomerphic strings:"+isomerphic);
    }

    private static boolean isIsomerphic(String s1, String s2) {
        if(s1.length()!=s2.length()) return false;
        Map<Character,Integer> map1=new HashMap<>();
        Map<Character,Integer> map2=new HashMap<>();

        for (int i=0;i<s1.length();i++)
        {
            if(!map1.containsKey(s1.charAt(i)))
            {
                map1.put(s1.charAt(i),i);
            }
            if(!map2.containsKey(s2.charAt(i)))
            {
                map2.put(s2.charAt(i),i);
            }
            if (map1.get(s1.charAt(i))!=map2.get(s2.charAt(i)))
                return false;
        }

        return true;
    }
}
