package StringsExercise;

public class RemoveParenthesis {
    public static String removeOuterParentheses(String s) {
        StringBuilder ans = new StringBuilder();
        int cnt = 0;
        for (int i = 0; i < s.length(); ++i) {
            char c = s.charAt(i);
            if (c == '(') {
                if (++cnt > 1) {
                    ans.append(c);
                }
            } else {
                if (--cnt > 0) {
                    ans.append(c);
                }
            }
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        String s = "((()())(())";
        String removeOuterParentheses = removeOuterParentheses(s);
        System.out.println(removeOuterParentheses);
    }
}
