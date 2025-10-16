package Practice24.PRACTICE2025.Arrays;

import java.util.Arrays;

public class ProdOfArrayExceptItself {
    public static void main(String[] args) {
        int[] arr={1,2,3,4};
        int[] res = prodArray(arr);
        //Arrays.stream(res).forEach(System.out::println);

        int[] result = prodArrayWithoutDivision(arr);
        Arrays.stream(result).forEach(System.out::println);

    }

    private static int[] prodArrayWithoutDivision(int[] arr) {
        int size=arr.length;
        int res[]=new int[size];
        for (int i=0;i<size;i++)
        {
            if(i==0)
            {
                res[i]=1;
            }
            else
            {
                res[i]=arr[i-1]*res[i-1];
            }
        }
        int rightMultiple=1;
        for (int i=size-1;i>=0;i--)
        {
            res[i]=res[i]*rightMultiple;
            rightMultiple=rightMultiple*arr[i];
        }
        return res;
    }

    private static int[] prodArray(int[] arr) {
        int multiple = Arrays.stream(arr).reduce(1, (x, y) -> x * y);
        //System.out.println(multiple);

        int[] result=new int[arr.length];
        for(int i = 0; i< arr.length; i++)
        {
            result[i]=multiple/ arr[i];
        }
        return result;
    }
}
