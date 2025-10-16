package DP.LCS;

public class LCSubstring {
    public static void main(String[] args) {
        String X="abcde";
        String Y="abdfc";
        int[][] S=new int[X.length()+1][Y.length()+1];

        System.out.println("Length of LC substring using tabular:"+lengthLCS(X,Y,X.length(),Y.length(),S));
    }

    private static int lengthLCS(String X, String Y, int n, int m, int[][] S) {
        int max=0;
        for(int i=0;i<n+1;i++) {
            for (int j = 0; j < m + 1; j++) {
                if (i == 0 || j == 0) {
                    S[i][j] = 0;
                } else if (X.charAt(i - 1) == Y.charAt(j - 1)) {
                    S[i][j] = 1 + S[i - 1][j - 1];
                }
                else
                {
                    S[i][j] = 0;
                }

                if(S[i][j]>max)
                    max=S[i][j];
            }
        }
        return max;
    }
}
