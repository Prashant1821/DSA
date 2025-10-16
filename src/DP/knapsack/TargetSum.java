package DP.knapsack;

public class  TargetSum {
    public static void main(String[] args) {
        int n = 4;
        int[] num = { 1,1,2,3};
        int sum = 1; //1+1+2-3 will give this result
        //so that means we can make two subsets {1,1,2} and {3} and do s1-s2=1
        //Therefore, s1-s2=1 and s1+s2=7
        //so s1=(7+1)/2
        int arraySum=0;
        for(int i=0;i<n;i++)
        {
            arraySum+=num[i];
        }

        if(sum>arraySum)
        {
            throw new RuntimeException("Invalid val");
        }

        int S=(sum+arraySum)/2;
        int[][] subset=new int[n+1][S+1];
        int noOfPossibilitiesForTargetSum = NoOfSubsetsOfDifference.noOfSubsetsWithDiff(num, S, n, subset);
        System.out.println(noOfPossibilitiesForTargetSum);

    }
}
