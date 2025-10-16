package Practice24.PRACTICE2025.Arrays;

public class MaxSubarraySum {
    public static void main(String[] args) {
        int[] arr={-2,1,-3,4,-1,2,1,-5,4};

        int max=arr[0];
        int sum=max;
        for (int i=1;i<arr.length;i++)
        {
            max = Math.max(max+arr[i], arr[i]);
            sum=Math.max(max,sum);
        }
        System.out.println("Max subarray sum:"+sum);
    }
}
