package DSA.LinearSeach;

import java.util.Arrays;

public class SearchIn2DArray {
    public static void main(String[] args) {
        int[][] arr={
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

       int index[]= search(arr,8);
        System.out.println("Row and col no. is:"+ Arrays.toString(index));
    }

    private static int[] search(int[][] arr, int element) {
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if (arr[row][col]==element)
                    return new int[]{row+1,col+1};
            }
        }
        return new int[] {-1,-1};
    }
}
