package Practice24.PRACTICE2025.Strings;

import java.util.Map;
import java.util.Stack;

public class ValidParenthesis {
    public static void main(String[] args) {
        String str = "()[]{}";
        System.out.println("Is Valid:"+isValidParenthesis(str));
    }

    private static boolean isValidParenthesis(String str) {
        Map<String, String> parenthesisMap = Map.of("}", "{",
                "]", "[",
                ")", "(");
        Stack<Character> paraStack=new Stack<>();

        for (Character c :
                str.toCharArray()) {
            if(parenthesisMap.containsKey(c.toString()))
            {
                Character poppedChar = paraStack.isEmpty() ? '#' : paraStack.pop();
                String strToMatch=parenthesisMap.get(c.toString());
                if(!poppedChar.toString().equals(strToMatch))
                {
                    return false;
                }
            }
            else
            {
                paraStack.push(c);
            }
        }
        return paraStack.isEmpty();
    }
}
