package Practice24.PRACTICE2025.Strings;

import java.util.ArrayList;
import java.util.List;

public class PalindromicSubstrings {
    
    public static void printPalindromicSubstrings(String s) {
        int n = s.length();
        System.out.println("Palindromic Substrings:");
        List<String> palList=new ArrayList<>();
        // Odd-length palindromes (center is a single character)
        for (int center = 0; center < n; center++) {
            int left = center, right = center;
            while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
                // Print the current palindrome substring
                System.out.println(s.substring(left, right + 1));
                palList.add(s.substring(left, right + 1));
                left--;
                right++;
            }
        }
        
        // Even-length palindromes (center is between two characters)
        for (int center = 0; center < n - 1; center++) {
            int left = center, right = center + 1;
            while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
                System.out.println(s.substring(left, right + 1));
                palList.add(s.substring(left, right + 1));
                left--;
                right++;
            }
        }
        System.out.println("No of Strings:"+palList.size());
    }
    
    public static void main(String[] args) {
        // Example string. For instance, "abbac"
        String input = "aaa";
        printPalindromicSubstrings(input);
    }
}