package Practice24.PRACTICE2025.Strings;

import java.util.HashMap;
import java.util.Map;

public class LongestRepeatingCharReplacement {

    public static void main(String[] args) {
        String str="AABABBA";
        int k=1;

        int left=0;
        Map<Character ,Integer> frequencyMap=new HashMap<>();
        int maxFrequency=0;
        int maxLength=0;
        for(int right=0;right<str.length();right++)
        {
            char currentChar = str.charAt(right);
            frequencyMap.put(currentChar,frequencyMap.getOrDefault(currentChar,0)+1);
            maxFrequency=Math.max(maxFrequency,frequencyMap.get(currentChar));
            if((right-left+1)-maxFrequency>k)
            {
                char leftChar = str.charAt(left);
                frequencyMap.put(leftChar,frequencyMap.get(leftChar)-1);
                left++;
            }
            maxLength=Math.max(maxLength,(right-left+1));
        }
        System.out.println("MaxLength:"+maxLength);
    }
}


        /*- right - left + 1 → The size of the current window
        Since left and right are inclusive indices, we add +1 to correctly count the number of elements.
        - maxFrequency → Count of the most frequent character in the window
        This tracks which character appears the most, so we know the minimum replacements needed to make the entire window identical.
        - (right - left + 1) - maxFrequency → Number of characters that need replacement
        This calculation tells us how many characters in the window are NOT the most frequent character.
        These characters are the ones we would need to replace.
*/

/*
Input: "AABABBA", k = 1
        We track maxFrequency, window size, and replacements.
        - Step 1: "A" → Window size = 1, maxFreq = 1, replacements needed = 0 → Valid
        - Step 2: "AA" → Window size = 2, maxFreq = 2, replacements needed = 0 → Valid
        - Step 3: "AAB" → Window size = 3, maxFreq = 2, replacements needed = 1 → Valid
        - Step 4: "AABA" → Window size = 4, maxFreq = 3, replacements needed = 1 → Valid
        - Step 5: "AABAB" → Window size = 5, maxFreq = 3, replacements needed = 2 (exceeds k=1) → Shrink window- Move left → "ABAB" → Window size = 4, valid again.
*/



