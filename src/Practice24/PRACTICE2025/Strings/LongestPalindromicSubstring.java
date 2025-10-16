package Practice24.PRACTICE2025.Strings;

import java.util.ArrayList;
import java.util.List;

public class LongestPalindromicSubstring {
    public static void main(String[] args) {
        String str="abcbas";
        System.out.println("Longest substring:"+longestPalindromicSubstring(str));
    }

    private static String longestPalindromicSubstring(String str) {
        // The goal is to identify the longest substring within a string s that reads the same forwards and backwards.
        // We use a center expansion method where each character (and the gap between characters) is treated
        // as the center of a potential palindrome.
        // Loop through each character in the string as a potential center

        String longestSubstring="";
        List<String> palindromeList=new ArrayList<>();
        for(int i=0;i<str.length();i++)
        {
            // Check for odd length palindrome (single center)
            String oddPalindrome = expandAroundCentre(str, i, i);
            // Check for even length palindrome (center is between i and i+1)
            String evenPalindrome = expandAroundCentre(str, i, i+1);
            palindromeList.add(oddPalindrome);
            palindromeList.add(evenPalindrome);
            String candidate = oddPalindrome.length() > evenPalindrome.length() ? oddPalindrome : evenPalindrome;
            if(candidate.length()>longestSubstring.length())
            {
                longestSubstring=candidate;
            }
        }
        return longestSubstring;
    }

    private static String expandAroundCentre(String str, int left, int right) {
        while (left>=0 && right<str.length()&& str.charAt(left)==str.charAt(right))
        {
            left--;
            right++;
        }
        return str.substring(left+1,right);
    }
}
