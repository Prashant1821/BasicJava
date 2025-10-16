package InstaBootCamp.BinarySearch;

public class MountainArray {
    public static void main(String[] args) {
        int[] arr={1,3,4,5,8,7,3,1};
        System.out.println("peak is:"+peak(arr));
    }

    private static int peak(int[] arr) {
        int start=0;
        int end=arr.length-1;
        while (start<=end)
        {
            int mid=start+(end-start)/2;
            if(arr[mid+1]>arr[mid])
                start=mid+1;
            else if(arr[mid+1]<arr[mid])
                end=mid;
        }
        return start;
    }
}
