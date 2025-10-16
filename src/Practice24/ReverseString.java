package Practice24;

public class ReverseString {
    public static void main(String[] args) {
        String str1="abcd";
        StringBuilder sb=new StringBuilder(str1);
        StringBuilder reverse = sb.reverse();
        System.out.println(reverse);

        String str2="I am java developer";
        StringBuilder sb2=new StringBuilder(str2);
        StringBuilder reverse2 = sb2.reverse();
        System.out.println(reverse2);


        System.out.println(reverseAndPreserveSpace(str2));
    }

    private static String reverseAndPreserveSpace(String str2) {
        int start=0;
        int end=str2.length()-1;

        char[] chars = str2.toCharArray();

        while (start<end)
        {
            if(chars[start]==' ')
            {
                start++;
            }

            else if(chars[end]==' ')
            {
                end--;
            }

            else{
                char temp=chars[start];
                chars[start]=chars[end];
                chars[end]=temp;
                start++;
                end--;
            }
        }

        return String.valueOf(chars);
    }
}
