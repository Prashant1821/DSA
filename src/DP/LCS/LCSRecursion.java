package DP.LCS;

public class LCSRecursion {
    public static void main(String[] args) {
        String X="abcdgh";
        int n=6;
        String Y="abedfhr";
        int m=7;

        //For LCS we compare index,index+1 or index-1
        //in heap and pea: LCS in ea not eap
        System.out.println("Length of LCS:"+lengthLCS(X,Y,n,m));

    }

    private static int lengthLCS(String X, String Y, int n, int m) {
        if(n==0||m==0)
            return 0;
        if(X.charAt(n-1)==Y.charAt(m-1))
        {
            return 1+lengthLCS(X,Y,n-1,m-1);
        }
        else
        {
            return Math.max(lengthLCS(X,Y,n,m-1),lengthLCS(X,Y,n-1,m));
        }
    }
}
