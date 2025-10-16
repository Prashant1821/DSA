package DP.knapsack;

import java.util.Arrays;

public class KnapsackMemoization {
    public static void main(String[] args) {
        //We'll make the matrix only for those variables which are changing like in this the capacity(W) and size of arrays(n)
        int profit[] = new int[] { 60, 100, 120 };
        int weight[] = new int[] { 10, 20, 30 };
        int W = 50;
        int n = profit.length;
        int[][] t=new int[n+1][W+1];
        Arrays.stream(t).forEach(row->Arrays.fill(row,-1));
        System.out.println(t);
       System.out.println("Max profit:"+knapSack(weight,profit,W,n,t));
    }

    private static int knapSack(int[] weight, int[] profit, int W, int n, int[][] t) {
        if(n==0||W==0)
            return 0;

        if(t[n][W]!=-1)
            return t[n][W];

        if(weight[n-1]<=W)
        {
            return t[n][W]=Math.max(profit[n-1]+knapSack(weight,profit,W-weight[n-1],n-1,t),knapSack(weight,profit,W,n-1,t));
        }
        else
        {
            return t[n][W]=knapSack(weight,profit,W,n-1,t);
        }

    }
}
