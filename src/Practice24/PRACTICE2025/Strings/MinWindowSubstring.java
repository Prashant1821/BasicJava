package Practice24.PRACTICE2025.Strings;

import java.util.HashMap;
import java.util.Map;

public class MinWindowSubstring {
    public static void main(String[] args) {
        String str = "ADOBECODEBANC";
        String t = "ABC";

        Map<Character, Integer> targetMap=new HashMap<>();
        for (Character c :
                t.toCharArray()) {
            targetMap.put(c, targetMap.getOrDefault(c, 0) + 1);
        }

        int start=0;
        int left=0;
        int minLength=Integer.MAX_VALUE;
        int required=targetMap.size();
        int formed=0;
        Map<Character, Integer> windowMap=new HashMap<>();
        for (int right=0;right<str.length();right++)
        {
            char currentChar = str.charAt(right);
            windowMap.put(currentChar,windowMap.getOrDefault(currentChar,0)+1);
            if(targetMap.containsKey(currentChar) && targetMap.get(currentChar)==(windowMap.get(currentChar)))
            {
                formed++;
            }

            while (formed==required)
            {
                if (right - left + 1 < minLength) {
                    minLength = right - left + 1;
                    start = left;
                }
                char leftChar = str.charAt(left);
                windowMap.put(leftChar, windowMap.get(leftChar) - 1);

                if(targetMap.containsKey(leftChar) && windowMap.get(leftChar)<targetMap.get(leftChar))
                {
                    formed--;
                }
                left++;
            }
        }

        String substring=minLength==Integer.MAX_VALUE?"":str.substring(start,start+minLength);
        System.out.println(substring);

    }

    /*Why is this condition here:  if(targetMap.containsKey(leftChar) && windowMap.get(leftChar)<targetMap.get(leftChar)) { formed--; }*/

    /*- Does leftChar belong to t?- targetMap.containsKey(leftChar):
    This ensures we only adjust formed if leftChar is a character we were tracking from t.
    If leftChar is not needed (not in t), removing it has no impact on formed.

    - Does its count drop below the required amount?- windowMap.get(leftChar) < targetMap.get(leftChar):
    This confirms that after reducing its count, leftChar is now below the required frequency in the current window.

- Decrease formed- If the window no longer contains enough of leftChar,
then formed must decrease since we no longer have all required characters at sufficient frequency.
*/


    /*- formed == required ensures that the window contains all necessary characters.
- When shrinking the window (moving left forward), we might remove a character needed to maintain a valid window.
 - If that happens, we must decrease formed, because the current window no longer meets the requirement.
*/






}
