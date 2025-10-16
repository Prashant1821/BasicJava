package JAVA8.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class TestString {
    public static void main(String[] args) {
        int[] arr={8,2,3,4,5};
        List<int[]> ints = Arrays.asList(arr);
        System.out.println(ints);
        List<Integer> list = Arrays.asList(1, 2, 3, 4);
        System.out.println(list);
        List<Integer> collect = Arrays.stream(arr).mapToObj(x->x).collect(Collectors.toList());
        System.out.println(collect);

        char[] chars={'a','b','c','d'};
        List<Character> charList = IntStream.range(0, chars.length).mapToObj(x -> chars[x]).collect(Collectors.toList());
        System.out.println(charList);

        List<Integer> collect1 = IntStream.range(0, arr.length).mapToObj(x -> arr[x]).collect(Collectors.toList());
        System.out.println(collect1);

        String str="apple";
        List<Character> collect2 = str.chars().mapToObj(x -> (char) x).collect(Collectors.toList());
        System.out.println(collect2);

        StringBuffer sb=new StringBuffer(str);
        String rev = sb.reverse().toString();
        System.out.println(
                rev
        );

        char c = str.charAt(2);
        System.out.println(c);

        String substring = str.substring(2);
        System.out.println(substring);

        System.out.println(str.substring(2,4));

        System.out.println(str.indexOf('p'));
        System.out.println(str.lastIndexOf('p'));
        System.out.println(str.indexOf("pl"));
        System.out.println(str.replace("pp","p"));

        String s="";
        System.out.println(s.isEmpty());
        System.out.println(s.isBlank());

        String st="   ";
        System.out.println(st.isEmpty());
        System.out.println(st.isBlank());

        System.out.println(String.format("Name is: %s, and age is: %d","George",20));

        String charString=new String(chars);
        System.out.println(charString);

        String test="dexter";
        char[] testChar = test.toCharArray();
        int start=0;
        int end=testChar.length-1;
        while (start<end)
        {
            char temp=testChar[start];
            testChar[start]=testChar[end];
            testChar[end]=temp;
            start++;
            end--;
        }
        String reversedText=new String(testChar);
        System.out.println("reversed text:"+reversedText);


    }
}
