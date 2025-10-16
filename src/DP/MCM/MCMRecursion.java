package DP.MCM;

public class MCMRecursion {

    public static void main(String[] args) {
        int[] arr={5,10,2,5};
        System.out.println(costMCM(arr,1,arr.length-1));
    }

    private static int costMCM(int[] arr, int i, int j) {
         int min=Integer.MAX_VALUE;
        if(i>=j) {
            return 0;
        }

        for (int k=i;k<=j-1;k++)
        {
            int tempAns=costMCM(arr,i,k)+costMCM(arr,k+1,j)+(arr[i-1]*arr[k]*arr[j]);
            if (tempAns<min)
            {
                min=tempAns;
            }
        }
        return min;
    }
}
