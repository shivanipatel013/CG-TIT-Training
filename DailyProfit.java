public class DailyProfit {
    static void findmaxProfit(int[] arr){

        int currentSum = 0;
        int maxSum = arr[0];

        for(int i=0;i<arr.length;i++){
            currentSum = Math.max(arr[i], currentSum +arr[i]);
            maxSum = Math.max(maxSum,currentSum);
        }
        System.out.println("Best Unbroken Streak Profit:"+maxSum);
    }

    public static void main(String[]args){
        int[] profits = {-2,1,-3,4,-1,2,1,-5};
        findmaxProfit(profits);
    }
}
