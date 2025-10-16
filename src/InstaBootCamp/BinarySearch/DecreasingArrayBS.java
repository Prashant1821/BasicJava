package InstaBootCamp.BinarySearch;

public class DecreasingArrayBS {
    public static void main(String[] args) {
        int[] arr={9,8,7,5,2};
        System.out.println("target is at index:"+searchDec(arr,5));
    }

    private static int searchDec(int[] arr, int target) {
        int start=0;
        int end=arr.length-1;
        while (start<=end)
        {
            int mid=start+(end-start)/2;
            if(arr[mid]>target)
                start=mid+1;
            else if(arr[mid]<target)
                end=mid-1;
            else
                return mid;
        }
        return -1;
    }

}
