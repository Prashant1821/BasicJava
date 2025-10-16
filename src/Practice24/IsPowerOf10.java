package Practice24;

public class IsPowerOf10 {
    public static void main(String[] args) {
        int num=11000;

        System.out.println("Is power of 10:"+isPower(num));
    }

    private static boolean isPower(int num) {
        if(num<=0)
            return false;

        if(num==10) {
            return true;
        }

        return isPower(num/10);
    }
}
