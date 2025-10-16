package Misc;
//Reverse a string
public class Practice1 {
    public static void main(String[] args) {
        String a="abc";
        String b="def";
        String s = a.concat(b);
        System.out.println(s);


        String c="";
        char[] charArray=a.toCharArray();
        for (int i=charArray.length;i>0;i--)
        {
            c+=String.valueOf(charArray[i-1]);
        }

        System.out.println("string:"+c);

        String d="";
        for(int i=a.length();i>0;i--){
            d+=a.charAt(i-1);
        }
        System.out.println("Reversed String:"+d);

        String str="abcde";

        int start=0;
        int end=str.length()-1;
        int mid=start+(end-start)/2;
        System.out.println(mid);

        while (start<=end)
        {
            char temp=str.charAt(start);
            str.replaceFirst(String.valueOf(str.charAt(start)),String.valueOf(str.charAt(end)));
            str.replaceFirst(String.valueOf(str.charAt(end)),String.valueOf(temp));
            start++;
            end--;
        }

        System.out.println(str);


    }
}
