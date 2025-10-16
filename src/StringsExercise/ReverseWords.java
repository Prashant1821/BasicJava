package StringsExercise;

import java.util.Stack;

public class ReverseWords {
    public static void main(String[] args) {
        String s = "TUF is great for interview preparation";
        Stack<String> revStack=new Stack<>();
        String[] strArray = s.split(" ");
        for (int i=0;i<strArray.length;i++)
        {
            revStack.push(strArray[i]);
        }

        String revString="";
        while (revStack.size()!=0){
            revString+=revStack.pop()+" ";
        }

        System.out.println(revString);
    }
}
