package DP.LCS;

import java.util.Arrays;

public class LCSTabular {
    public static void main(String[] args) {
        String X="abcdgh";
        String Y="abedfhr";
        int[][] S=new int[X.length()+1][Y.length()+1];

        System.out.println("Length of LCS using tabular:"+lengthLCS(X,Y,X.length(),Y.length(),S));
    }

    private static int lengthLCS(String X, String Y, int n, int m, int[][] S) {
        for(int i=0;i<n+1;i++)
        {
            for (int j=0;j<m+1;j++)
            {
                if(i==0||j==0)
                {
                    S[i][j]=0;
                }
                else if(X.charAt(i-1)==Y.charAt(j-1))
                {
                    S[i][j]=1+S[i-1][j-1];
                }
                else
                {
                    S[i][j]=Math.max(S[i][j-1],S[i-1][j]);
                }
            }
        }
        return S[n][m];
    }
}
