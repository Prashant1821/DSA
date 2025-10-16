package DP.MCM;

import java.util.Arrays;

public class MCMMemoization {
    public static void main(String[] args) {
        int[] arr={5,10,2,5};
        int[][] S=new int[100][100];
        Arrays.stream(S).forEach(x->Arrays.fill(x,-1));
        System.out.println(costMCM(arr,1,arr.length-1,S));
    }

    private static int costMCM(int[] arr, int i, int j, int[][] S) {
        if(i>=j) {
            return 0;
        }
        if(S[i][j]!=-1)
            return S[i][j];

        S[i][j]=Integer.MAX_VALUE;
        for (int k=i;k<=j-1;k++)
        {
            S[i][j]=Math.min(S[i][j],costMCM(arr,i,k,S)+costMCM(arr,k+1,j,S)+(arr[i-1]*arr[k]*arr[j]));
        }
        return S[i][j];
    }
}
