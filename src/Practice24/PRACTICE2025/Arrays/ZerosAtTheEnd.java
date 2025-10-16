package Practice24.PRACTICE2025.Arrays;

import java.util.Arrays;

public class ZerosAtTheEnd {
    public static void main(String[] args) {
        int[] arr={0,1,0,2,3,0,4,0,0,0,4};
        zerosAtEnd(arr);
        System.out.println("Zeros at end: "+ Arrays.toString(arr));
    }

    private static void zerosAtEnd(int[] arr) {
        int i=0;
        int point=0;
        while (i<arr.length)
        {
            if(arr[i]==0)
                i++;
            else
            {
                int temp=arr[point];
                arr[point]=arr[i];
                arr[i]=temp;
                point++;
                i++;
            }
        }
    }
}
