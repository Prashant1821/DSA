package DP.knapsack;

import java.util.ArrayList;
import java.util.List;

public class MinSubsetSumDifference {
    public static void main(String[] args) {
        int n = 3;
        int num[] = { 1, 2,7};
        int S=0;
        boolean subset[][];
        for (int i=0;i<n;i++)
        {
            S+=num[i];
        }
        subset=new boolean[n + 1][S + 1];
        List<Integer> diffList=minSubsetDiff(num,S,n,subset);
        int min=S;
        for (int d:diffList)
        {
            min=Math.min(min,(S-(2*d)));
        }
        System.out.println("Min subset sum:"+min);
    }

    private static List<Integer> minSubsetDiff(int[] num, int S, int n, boolean[][] subset) {
        List<Integer> diffList=new ArrayList<>();
        for (int i=0;i<n+1;i++)
        {
            for (int j=0;j<S+1;j++) {
                if (i == 0) {
                    subset[i][j] = false;
                } else if (num[i - 1] <= j) {
                    subset[i][j] = subset[i - 1][j - num[i - 1]] || subset[i - 1][j];
                } else
                    subset[i][j] = subset[i - 1][j];

                if (j == 0) {
                    subset[i][j] = true;
                }

                if(i==n && j<S/2 &&subset[i][j])
                {
                    diffList.add(j);
                }
            }
        }
        return diffList;
    }
}
