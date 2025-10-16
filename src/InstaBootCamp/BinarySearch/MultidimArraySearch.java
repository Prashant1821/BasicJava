package InstaBootCamp.BinarySearch;

public class MultidimArraySearch {
    public static void main(String[] args) {
        int[][] arr={
                {1,2,3},
                {2,3,4},
                {5,6,7}
        };
        int[] res = mSearch(arr, 5);
        System.out.println("target is at index: row:"+res[0]+" col:"+res[1]);
    }

    private static int[] mSearch(int[][] arr, int target) {
        int row=0;
        int col=arr.length-1;
        while (row<=arr.length-1&&col>=0)
        {
            if(arr[row][col]==target)
                return new int[]{row,col};
            else if(target>arr[row][col])
                row++;
            else
                col--;
        }
        return new int[]{-1};
    }
}
