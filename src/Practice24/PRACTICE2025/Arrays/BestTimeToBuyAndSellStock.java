package Practice24.PRACTICE2025.Arrays;

//Similar to Kadane's
public class BestTimeToBuyAndSellStock {
    public static void main(String[] args) {
        int[] arr={7,1,5,3,6,4};
        int maxProfit = bestTime(arr);
        System.out.println("Max profit:"+maxProfit);
    }

    private static int bestTime(int[] arr) {
        int maxProfit=0;
        int minBuy=arr[0];
        for (int i=1;i<arr.length;i++)
        {
            maxProfit=Math.max(maxProfit,arr[i]-minBuy);
            minBuy=Math.min(minBuy,arr[i]);
        }
            return maxProfit;
    }
}
