package DP.LCS;

//Same logic is valid for Min no of insertion to make palindrome
public class MinNumOfDeletionsToMakePalindrome {
    public static void main(String[] args) {
        String X="agbcba";
        StringBuffer s=new StringBuffer(X);
        String reverseX = String.valueOf(s.reverse());
        System.out.println(reverseX);

        //No. of deletions is inversely prop to length of palindrome
        int[][] S=new int[X.length()+1][reverseX.length()+1];
        int lengthOfLongestPalindromicSeq=lps(X,reverseX,X.length(),reverseX.length(),S);

        //String length- lengthOfLongestPalindromicSeq will be equal to min deletions and also insertions

        int minDeletions=X.length()-lengthOfLongestPalindromicSeq;
        System.out.println("Min no of deletions for the palindrome:"+minDeletions);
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
