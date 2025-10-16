package DP.LCS;

public class MinNumOfInsertionAndDeletion {
    public static void main(String[] args) {
        String source="heap";
        String target="pea";

        //Now firstly we find out LCS which will tell us about the common in source and target strings
        //Now in above lcs is: "ea"
        //Now we'll subtract lcs from source and that will tell us the chars that we need to delete from source to make it target
        //heap-ea="hp" So, no of deletions is 2
        //Now we'll subtract lcs from target and that will tell us the chars that we need to add to source to make it target
        //pea-ea="p" So, num of insertions is 1

        int[][] S=new int[source.length()+1][target.length()+1];
        int lcs= lengthLCS(source,target,source.length(),target.length(),S);
        System.out.println("lcs:"+lcs);
        int deletions=source.length()-lcs;
        System.out.println("No of deletions in source to transform to target:"+deletions);
        int insertions=target.length()-lcs;
        System.out.println("No of insertions in source to transform to target:"+insertions);

    }

    private static int lengthLCS(String source, String target, int n, int m, int[][] S) {
        for (int i=0;i<n+1;i++)
        {
            for (int j=0;j<m+1;j++)
            {
                if(i==0||j==0)
                    S[i][j]= 0;
                else if(source.charAt(i-1)==target.charAt(j-1))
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
