package DP.knapsack;

public class KnapsackTabular{
    public static void main(String[] args) {
        int weight[] = new int[] { 10, 20, 30 };
        int profit[] = new int[] { 60, 100, 120 };
        int W = 50;
        int n = profit.length;
        int[][] t=new int[n+1][W+1];
        System.out.println("Max profit:"+knapSack(weight,profit,W,n,t));
    }

    private static int knapSack(int[] weight, int[] profit, int W, int n, int[][] t) {
        for (int i=0;i<n+1;i++)
        {
            for (int j=0;j<W+1;j++)
            {
                if(i==0||j==0)
                {
                    t[i][j]=0;
                }
                else if(weight[i-1]<=j)
                {
                    t[i][j]=Math.max(profit[i-1]+t[i-1][j-weight[i-1]],t[i-1][j]);
                }
                else
                {
                    t[i][j]=t[i-1][j];
                }
            }
        }
        return t[n][W];
    }
}
