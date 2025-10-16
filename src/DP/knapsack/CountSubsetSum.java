package DP.knapsack;

public class CountSubsetSum {
    public static void main(String[] args) {
        int n = 3;
        int num[] = { 1, 2,3};
        int S = 3;
        int[][] subset=new int[n+1][S+1];
        System.out.println("Count of subsets with sum "+S+" :"+countSubset(num,S,n,subset));
    }

    private static int countSubset(int[] num, int S, int n, int[][] subset) {
            for (int i=0;i<n+1;i++)
            {
                for (int j=0;j<S+1;j++)
                {
                    if(i==0)
                    {
                        subset[i][j]=0;
                    }
                    else if(num[i-1]<=j)
                    {
                        subset[i][j]=subset[i-1][j-num[i-1]]+subset[i-1][j];
                    }
                    else
                    {
                        subset[i][j]=subset[i-1][j];
                    }

                    if(j==0)
                    {
                        subset[i][j]=1;
                    }
                }
            }
            return subset[n][S];
    }
}
