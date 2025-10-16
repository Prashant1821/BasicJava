package Practice24;

public class IsPowerOf5 {
    public static void main(String[] args) {
        int num=625;

        System.out.println("Is power of 5:"+isPower(num));
    }

    private static boolean isPower(int num) {
        if(num<=0)
            return false;

        if(num==5)
            return true;
        return isPower(num/5);
    }
}
