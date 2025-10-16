package DP.knapsack;

public class KnapsackRecursive {
    public static void main(String[] args) {
        int profit[] = new int[] { 60, 100, 120 };
        int weight[] = new int[] { 10, 20, 30 };
        int W = 50;
        int n = profit.length;
        System.out.println("Max profit:"+knapSack(weight,profit,W,n));
    }

    private static int knapSack(int[] weight, int[] profit, int W, int n) {
        if(n==0||W==0)
            return 0;

        if(weight[n-1]<=W)
        {
            return Math.max(profit[n-1]+knapSack(weight,profit,W-weight[n-1],n-1),knapSack(weight,profit,W,n-1));
        }
        else
        {
            return knapSack(weight,profit,W,n-1);
        }
    }
}
