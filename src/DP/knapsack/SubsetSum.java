package DP.knapsack;


//For knapsack like problem what to see:
//1. We'll be given an array or 2 array
//2. We'll have to make choice from the elements of that array either to take one element or move to next in order to achieve a goal
//3. Like in knapsack the goal was the weight W of knapsack

//We'll make sub-problems by making a matrix of size+1 of the array and W+1 of the goal
public class SubsetSum {
    public static void main(String[] args) {
        int n = 5;
        int num[] = { 1, 5, 3, 7, 4 };
        int S = 12;
        boolean subset[][] = new boolean[n + 1][S + 1];

        System.out.println("Is sum present:"+subSet(num,S,n,subset));
    }

    private static boolean subSet(int[] num, int S, int n, boolean[][] subset) {
        for (int i=0;i<n+1;i++)
        {
            for (int j=0;j<S+1;j++)
            {
                if(i==0) {
                    subset[i][j] = false;
                }
                //check if sum can be obtained
                //        // by any of the following
                //        // (a) including the last element
                //        // (b) excluding the last element
                else if(num[i-1]<=j)  //We have to put this condition before checking 0 for j otherwise when i will be zero Array index out of bound will come
                {
                    subset[i][j]=subset[i-1][j-num[i-1]] || subset[i-1][j];
                }
                else
                    subset[i][j]=subset[i-1][j];

                if(j==0) {
                    subset[i][j] = true;
                }
            }
        }
        return subset[n][S];
    }
}
