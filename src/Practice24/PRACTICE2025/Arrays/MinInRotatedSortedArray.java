package Practice24.PRACTICE2025.Arrays;

public class MinInRotatedSortedArray {
    public static void main(String[] args) {
        int[] arr={3,4,5,1,2};
        System.out.println("Minimum is:"+ min(arr));
    }

    private static int min(int[] arr) {
        int start=0;
        int end=arr.length-1;
        while (start<end)
        {
            int mid=start+(end-start)/2;
            if(arr[mid]>arr[mid+1])
            {
                start=mid+1;
            }
            else if(arr[mid]<arr[mid+1])
            {
                end=mid;
            }
        }
            return arr[start];
    }
}
