package Practice24;

import java.util.HashSet;
import java.util.Set;

public class PangramString {
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the lazy dog";
        if (checkPangram(str))
            System.out.println("It is a Pangram");
        else
            System.out.println("It is Not a Pangram");
    }

    private static boolean checkPangram(String str) {
        Set<Character> set=new HashSet<>();

        for (int i=0;i<str.length();i++)
        {
            if(str.charAt(i)>='a' && str.charAt(i)<='z')
            {
                set.add(str.charAt(i));
            }

            if(str.charAt(i)>='A' && str.charAt(i)<='Z')
            {

                set.add(Character.toLowerCase(str.charAt(i)));
            }
        }

        if(set.size()==26)
            return true;

        return false;
    }
}
