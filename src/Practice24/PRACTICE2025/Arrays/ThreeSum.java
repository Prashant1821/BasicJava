package Practice24.PRACTICE2025.Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Technique is 2 pointers: firstly with each iteration we will have a fixed element at an index
//Then we will fix 2 pointers one left(+1) and one right(at the end length-1) then go ahead with logic
public class ThreeSum {
    public static void main(String[] args) {
        int[] arr={-1,0,1,2,-1,-4};
        System.out.println("Triplets having sum=0: "+threeSumArrayList(arr));
    }

    private static List<List<Integer>> threeSumArrayList(int[] arr) {
        List<List<Integer>> result=new ArrayList<>();
        if(arr.length<3)
        {
            return result;
        }

        Arrays.sort(arr);
        for(int i=0;i<arr.length-2;i++)
        {
            //imp
            //This condition is coz since array is sorted then it might be possible that with same fixed element(arr[i]) we get same triplets
            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }

            int left=i+1;
            int right=arr.length-1;
            while (left<right) {
                int sum = arr[left] + arr[right] + arr[i];
                if(sum==0)
                {
                    result.add(Arrays.asList(arr[i],arr[left],arr[right]));
                    // Skip duplicate numbers at the left pointer, if we found triplet then its possible with same left/right pointer we get same triplet
                    while (left < right && arr[left] == arr[left + 1]) {
                        left++;
                    }
                    // Skip duplicate numbers at the right pointer.
                    while (left < right && arr[right] == arr[right - 1]) {
                        right--;
                    }
                    // Move both pointers after processing a valid triplet.
                    left++;
                    right--;

                }
                else if(sum<0)
                {
                    left++;
                }
                else
                    right--;
            }
        }

        return result;
    }

    /*An Example to Illustrate
    Consider the sorted array:
            [-1, -1, 0, 1, 2]


    Iteration with i = 0 (Fixed Element: -1)
            - Fixed element: nums[0] = -1
            - Set pointers:
            - left = 1 (value: -1)
            - right = 4 (value: 2)
            - Calculate the sum:
    Sum = -1 + (-1) + 2 = 0
    You add the triplet [-1, -1, 2] to results.
            - Move pointers:
    Then, after skipping any duplicates in the two-pointer phase, the pointers eventually find another valid triplet:
            [-1, 0, 1] (for example, when left moves to index 2 (0) and right moves to index 3 (1)).
            - Result after i = 0:
    You have these triplets:
            [-1, -1, 2] and [-1, 0, 1].

    Iteration with i = 1 (Fixed Element: -1 Again)
            - Fixed element: nums[1] = -1
    Notice that this fixed element is the same as for i = 0.
            - Set pointers:
            - Now, left = 2 (value: 0)
            - And right = 4 (value: 2)
            - Calculate the sum:
    Sum = -1 + 0 + 2 = 1 (which is not 0)
    The two-pointer search would eventually move pointers and may again find the triplet [-1, 0, 1]—the same triplet you already found when i = 0.

    So, for i = 1, even if the left/right pointer mechanics are different (starting at different positions), the fixed number is still -1. This means any valid triplet you find in this iteration—like [-1, 0, 1]—will duplicate one you already included in the result when i was 0.
    Why Skip It?
    Because the array is sorted, all triplets starting with -1 will be discovered in the first occurrence (i.e. i = 0). Processing the second occurrence (i.e. i = 1) will only re-create triplets that have already been added
*/

}
