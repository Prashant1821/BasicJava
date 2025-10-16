package InstaBootCamp.BinarySearch;

public class InfiniteArray {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        System.out.println("target is at index:"+search(arr,14));
    }

    private static int search(int[] arr, int target) {
        int start=0;
        int end=1;
        while (arr[end]<target)
        {
            int temp=end;
            end=end+(end-start)*2;
            start=temp+1;
        }
        return bs(arr,start,end,arr,target);
    }

    private static int bs(int[] arr, int start, int end, int[] arr1,int target) {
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
