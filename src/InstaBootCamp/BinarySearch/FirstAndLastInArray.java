package InstaBootCamp.BinarySearch;

public class FirstAndLastInArray {
    public static void main(String[] args) {
        int[] arr={5,7,7,8,8,8,10};
        int first=searchFirstAndLast(arr,8,true);
        int last=searchFirstAndLast(arr,8,false);
        int[] indexes={first,last};
        System.out.println("target is at index:"+indexes[0]+":"+indexes[1]);
    }

    private static int searchFirstAndLast(int[] arr, int target,boolean firstFlag) {
        int start=0;
        int end=arr.length-1;
        int ans=-1;
        while (start<=end)
        {
            int mid=start+(end-start)/2;
            if(target>arr[mid])
                start=mid+1;
            else if(target<arr[mid])
                end=mid-1;
            else {
                ans = mid;
                if(firstFlag)
                    end=mid-1;
                else
                    start=mid+1;
            }
        }
        return ans;
    }
}
