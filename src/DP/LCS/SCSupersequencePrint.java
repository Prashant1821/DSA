package DP.LCS;

public class SCSupersequencePrint {
    public static void main(String[] args) {
        String X="abcdgh";
        String Y="abedfhr";
        int[][] S=new int[X.length()+1][Y.length()+1];

        lengthLCS(X,Y,X.length(),Y.length(),S);
        System.out.println("SCS using tabular:"+printSCS(X,Y,X.length(),Y.length(),S));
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

    private static String printSCS(String X, String Y, int n, int m, int[][] S) {
        String scs="";
        int i=n;
        int j=m;
        while (i>0 && j>0) {
            if (X.charAt(i - 1) == Y.charAt(j - 1)) {
                scs = X.charAt(i - 1)+scs ;
                i--;
                j--;
            } else {
                if (S[i][j-1] >= S[i-1][j]) {
                    scs = Y.charAt(j - 1)+scs ;
                    j--;
                } else {
                    scs = X.charAt(i - 1)+scs ;
                    i--;
                }
            }
        }

        while (i>0)
        {
            scs=X.charAt(i - 1)+scs;
            i--;
        }
        while (j>0)
        {
            scs=Y.charAt(j - 1)+scs;
            j--;
        }
        return scs;
    }
}
