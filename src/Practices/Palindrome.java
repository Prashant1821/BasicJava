package Practices;

public class Palindrome {

    public static void main(String[] args) {
        String str="abcdcb";

        String reverse="";

            for(int j=str.length()-1;j>=0;j--){
              reverse+=str.charAt(j);
            }
        if(str.equals(reverse))
            System.out.println("Palindrome");
        else
            System.out.println("Not palindrome!!!");


        int num=12321;
        int rverse=0;
        int temp=num;
        while(num>0){
            rverse=rverse*10+num%10;
            num=num/10;
        }
        System.out.println(rverse);
        if (temp==rverse)
            System.out.println("Palindrome");
        else
            System.out.println("Not palindrome!!!");
    }
}
