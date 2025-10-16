package Practice24.PRACTICE2025.Arrays;

public class MaxSubArrayProduct {
    public static void main(String[] args) {
        int[] arr={2,3,-2,4};

        int maxEnd=arr[0];
        int prod=maxEnd;
        for (int i=1;i<arr.length;i++)
        {
            maxEnd=Math.max(maxEnd*arr[i],arr[i]);
            prod=Math.max(maxEnd,prod);
        }

        System.out.println(prod);
    }
}
