package DP.LCS;

import java.util.Arrays;

public class LCSMemoization {
    public static void main(String[] args) {
        String X="abcdgh";
        String Y="abedfhr";
        int[][] S=new int[X.length()+1][Y.length()+1];
        Arrays.stream(S).forEach(x->Arrays.fill(x,-1));

        System.out.println("Length of LCS using memoization:"+lengthLCS(X,Y,X.length(),Y.length(),S));
    }

    private static int lengthLCS(String X, String Y, int n, int m, int[][] S) {
        if(m==0||n==0)
            return 0;

        if(S[n][m]!=-1)
            return S[n][m];

        if(X.charAt(n-1)==Y.charAt(m-1))
        {
            S[n][m]=1+lengthLCS(X,Y,n-1,m-1,S);
            return S[n][m];
        }
        else
        {
            S[n][m]=Math.max(lengthLCS(X,Y,n,m-1,S),lengthLCS(X,Y,n-1,m,S));
            return S[n][m];
        }
    }
}
