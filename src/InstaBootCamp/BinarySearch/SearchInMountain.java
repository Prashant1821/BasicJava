package InstaBootCamp.BinarySearch;

public class SearchInMountain {
    public static void main(String[] args) {
        int[] arr={1,2,3,5,6,4,3,2,1};
        int indexOfTarget = findInMountain(arr, 4);
        System.out.println("Index:"+indexOfTarget);
    }

    private static int findInMountain(int[] arr, int target) {
        int start=0;
        int end=arr.length-1;
        while (start<end)
        {
            int mid=start+(end-start)/2;
            if(arr[mid+1]>arr[mid])
                start=mid+1;
            else if(arr[mid+1]<arr[mid])
                end=mid;
        }
        if(arr[start]==target)
            return start;
        int firstHalf = binarySearch(arr, 0, start, target);
        if(firstHalf==-1)
            return reverseBinarySearch(arr, start, arr.length-1, target);

        return firstHalf;
    }

    private static int reverseBinarySearch(int[] arr, int start, int end, int target) {
        while (start<=end)
        {
            int mid=start+(end-start)/2;
            if(target>arr[mid])
                end=mid-1;
            else if(target<arr[mid])
                start=mid+1;
            else
                return mid;

        }
        return -1;
    }

    private static int binarySearch(int[] arr, int start, int end, int target) {
        while (start<=end)
        {
            int mid=start+(end-start)/2;
            if(target>arr[mid])
                start=mid+1;
            else if(target<arr[mid])
                end=mid-1;
            else
                return mid;
        }
        return -1;
    }
}
