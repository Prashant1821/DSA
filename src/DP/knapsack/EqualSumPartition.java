package DP.knapsack;

public class EqualSumPartition {
    public static void main(String[] args) {
        int n = 5;
        int num[] = { 1, 5, 3, 7, 4 };
        boolean isEqualPartition=false;
        int sum=0;
        boolean subset[][];
        for (int i=0;i<n;i++)
        {
            sum+=num[i];
        }
        if(sum%2!=0)
        {
            isEqualPartition=false;
        }
        else
        {
            int S=sum/2;
            subset=new boolean[n + 1][S + 1];
            isEqualPartition=subsetSum(num,S,n,subset);
        }

        System.out.println("Is equal sum partition possible:"+isEqualPartition);
    }

    private static boolean subsetSum(int[] num, int S, int n, boolean[][] subset) {
        for (int i=0;i<n+1;i++)
        {
            for (int j=0;j<S+1;j++)
            {
                if(i==0)
                {
                    subset[i][j]=false;
                }
                else if(num[i-1]<=j)
                {
                    subset[i][j]=subset[i-1][j-num[i-1]] || subset[i-1][j];
                }
                else
                {
                    subset[i][j]=subset[i-1][j];
                }
                if (j==0)
                {
                    subset[i][j]=true;
                }
            }
        }
        return subset[n][S];
    }
}
