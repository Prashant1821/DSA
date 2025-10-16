package DP.LCS;

public class PrintLCS {
    public static void main(String[] args) {
        String X="abcdgh";
        String Y="abedfhr";
        String[][] S=new String[X.length()+1][Y.length()+1];

        System.out.println("LCS using tabular:"+printLCS(X,Y,X.length(),Y.length(),S));

        int[][] T=new int[X.length()+1][Y.length()+1];
        lengthLCS(X,Y,X.length(),Y.length(),T);
        System.out.println("LCS using tabular:"+printLCS2(X,Y,X.length(),Y.length(),T)); //By Aditya's method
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
    private static String printLCS2(String X, String Y, int n, int m, int[][] S) {
        int i=n;
        int j=m;
        String lcs="";
        while (i>0 && j>0)
        {
            if(X.charAt(i-1)==Y.charAt(j-1))
            {
                lcs=X.charAt(i-1)+lcs;
                i--;
                j--;
            }
            else {
                if(S[i][j-1]>=S[i-1][j])
                {
                    j--;
                }
                else
                {
                    i--;
                }
            }
        }
        return lcs;
    }

    private static String printLCS(String X, String Y, int n, int m, String[][] S) {
        for(int i=0;i<n+1;i++)
        {
            for (int j=0;j<m+1;j++)
            {
                if(i==0||j==0)
                {
                    S[i][j]="";
                }
                else if(X.charAt(i-1)==Y.charAt(j-1))
                {
                    S[i][j]=S[i-1][j-1]+X.charAt(i-1);
                }
                else
                {
                    if(S[i][j-1].length()>=S[i-1][j].length())
                    {
                        S[i][j]=S[i][j-1];
                    }
                    else
                    {
                        S[i][j]=S[i-1][j];
                    }
                }
            }
        }
        return S[n][m];
    }
}
