package InstaBootCamp.BinarySearch;

public class SmallestLetterGreaterThanTarget {
    public static void main(String[] args) {
        String[] arr={"c","f","m","p"};
        System.out.println("target letter at index:"+smallestLetter(arr,"b"));
    }

    private static String smallestLetter(String[] arr, String target) {
        int start=0;
        int end=arr.length;
        while (start<=end)
        {
            int mid=start+(end-start)/2;
            if(target.compareTo(arr[mid])>0)
                start=mid+1;
            else if(target.compareTo(arr[mid])<0)
                end=mid-1;
            else
                return arr[mid];
        }
        return arr[start];
    }
}
