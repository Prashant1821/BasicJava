package StringsExercise;

import java.util.Arrays;

public class SortCharsASCII {
    public static void main(String[] args) {
        String s="Example1";
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        System.out.println("Sorted as per ASCII:"+String.valueOf(chars));
    }
}
