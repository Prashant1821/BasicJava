package Practice24;

import java.util.stream.IntStream;

public class WeightOfString {
    public static void main(String[] args) {
        String str="Apple";
        System.out.println(weightOfString(str));
    }

    private static int weightOfString(String str) {
        int weight=0;
        for (int i=0;i<str.length();i++)
        {
            char c = Character.toLowerCase(str.charAt(i));
            if(c>=97 && c<=122)
            {
                weight+=c-96;
            }
        }
        return weight;
    }
}
