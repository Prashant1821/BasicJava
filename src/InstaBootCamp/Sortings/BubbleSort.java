package InstaBootCamp.Sortings;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr={2,5,3,1,4};
        bubbeSort(arr);
        for (int a:arr)
        {
            System.out.println(a);
        }
    }

    private static void bubbeSort(int[] arr) {
        for (int i=0;i<arr.length;i++)
        {
            boolean swapFlag=false;
            for (int j=1;j<arr.length-i;j++)
            {
                if(arr[j]<arr[j-1])
                {
                    int temp=arr[j];
                    arr[j]=arr[j-1];
                    arr[j-1]=temp;
                    swapFlag=true;
                }
            }
            if(!swapFlag)
                break;
        }
    }
}
