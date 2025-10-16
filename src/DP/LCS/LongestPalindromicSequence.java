package DP.LCS;

public class LongestPalindromicSequence {
    public static void main(String[] args) {
        String X="agbcba";
        //Longest palindromic sequence is found by LCS of string and reverse of string
        StringBuffer s=new StringBuffer(X);
        String reverseX = String.valueOf(s.reverse());
        System.out.println(reverseX);

        int[][] S=new int[X.length()+1][reverseX.length()+1];
        int lengthOfLongestPalindromicSeq=lps(X,reverseX,X.length(),reverseX.length(),S);
        System.out.println("lengthOfLongestPalindromicSeq:"+lengthOfLongestPalindromicSeq);
    }

    private static int lps(String X, String Y, int n, int m, int[][] S) {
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
