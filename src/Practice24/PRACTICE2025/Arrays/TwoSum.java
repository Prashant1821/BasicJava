package Practice24.PRACTICE2025.Arrays;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public static void main(String[] args) {
        int[] arr={2,7,11,15};
        int target=17;
        int[] result = result(arr, target);
        System.out.println(result[0]+" ,"+result[1]);
    }

    private static int[] result(int[] arr,int target) {
        Map<Integer,Integer> map=new HashMap<>();
        for (int i=0;i<arr.length;i++)
        {
            if(map.containsKey(arr[i]))
            {
                return new int[]{map.get(arr[i]),i};
            }
            map.put(target-arr[i],i);
        }
        return new int[]{-1,-1};
    }
}
