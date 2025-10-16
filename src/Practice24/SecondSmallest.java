package Practice24;

import java.util.Arrays;

public class SecondSmallest {
    public static void main(String[] args) {
        int[] nums={2,4,8,6,5};
        int asInt1 = Arrays.stream(nums).sorted().skip(1).findFirst().getAsInt();
        System.out.println(asInt1);
        double[] num={2.4,6.2,1.2,4.8};
        double asDouble = Arrays.stream(num).max().getAsDouble();
        System.out.println(asDouble);
    }


}
