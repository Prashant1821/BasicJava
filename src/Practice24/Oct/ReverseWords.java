package Practice24.Oct;

public class ReverseWords {
    public static void main(String[] args) {
        String str="TUF is great for interview preparation";
        System.out.println("After reversing words: ");
        System.out.println(str);

        String[] s = str.split(" ");
        String rev="";
        for (int i=s.length-1;i>=0;i--)
        {
            rev+=s[i]+" ";
        }
        System.out.println(rev);
    }
}
