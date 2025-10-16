package DP.knapsack;

public class NoOfSubsetsOfDifference {
    public static void main(String[] args) {
        int n = 4;
        int[] num =  { 2,4,5,6};
        int diff = 3;

        int sum=0;
        for(int i=0;i<n;i++)
        {
            sum+=num[i];
        }
        if(diff>sum)
        {
            throw new RuntimeException("Invalid val");
        }
        int S=(diff+sum)/2;

        int[][] subset=new int[n+1][S+1];
        System.out.println("Subsets with given difference:"+noOfSubsetsWithDiff(num,S,n,subset));
    }

    public static int noOfSubsetsWithDiff(int[] num, int S, int n,int[][] subset) {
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
