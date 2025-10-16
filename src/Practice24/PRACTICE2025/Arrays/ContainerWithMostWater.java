package Practice24.PRACTICE2025.Arrays;

public class  ContainerWithMostWater {
    public static void main(String[] args) {
        int[] arr={1,8,6,2,5,4,8,3,7};
        System.out.println("Container with most water:"+mostWater(arr));
    }

    private static int mostWater(int[] arr) {
        int maxWater=0;
        int left=0;
        int right=arr.length-1;
        while (left<right)
        {
            int height=Math.min(arr[left],arr[right]);
            int width=right-left;
            int volume=height*width;
            maxWater=Math.max(maxWater,volume);
            if(arr[left]<arr[right])
            {
                left++;
            }
            else
                right --;
        }
        return maxWater;
    }
}
