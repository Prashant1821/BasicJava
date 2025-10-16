package JAVA8.practice;

public class TestInteger {
    public static void main(String[] args) {

        //count digits
        int a=234567879;
        int v = (int) Math.log10(a)+1;
        System.out.println(v);

        int count=0;
        while (a>0)
        {
            a=a/10;
            count++;
        }
        System.out.println(count);


    }
}
