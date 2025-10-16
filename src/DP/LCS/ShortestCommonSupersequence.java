package DP.LCS;

public class ShortestCommonSupersequence {
    public static void main(String[] args) {
        String X="abcdgh";
        String Y="abedfhr";
        int[][] S=new int[X.length()+1][Y.length()+1];

        System.out.println("Length of LCS using tabular:"+lengthLCS(X,Y,X.length(),Y.length(),S));
        int lcs=lengthLCS(X,Y,X.length(),Y.length(),S);
        //If we talk about longet common supersequence so it'll be made by appending above 2 strings
        //abcdgh+abedfhr= abcdghabedfhr
        String appendedString=X+Y;

        //Shortest common supersequence will be made by subtracting longest common subsequence from longest common supersequence above
        //abcdghabedfhr-abdh=abcedfghr
        System.out.println("Shortest common supersequence length:"+(appendedString.length()-lcs));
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
