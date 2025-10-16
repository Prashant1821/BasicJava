package Practice24;

import java.util.HashSet;
import java.util.OptionalInt;
import java.util.Set;

public class FirstNonRepeatedChar {
    public static void main(String[] args) {
        String str="aabccdff";
        char fnc=' ';
        for (char c:str.toCharArray())
        {
            if(str.indexOf(c)==str.lastIndexOf(c))
            {
                fnc=c;
                break;
            }
        }

        System.out.println("First n c:"+fnc);
    }
}
