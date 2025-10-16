package Practice;

import java.util.Arrays;

public class LinearSearch {
    public static void main(String[] args) {
        int[] arr1={2,5,1,7,8};
        //search in 1D array
        System.out.println("Index:"+search(arr1,7));
        System.out.println("Max in array:"+max(arr1));

        int[][] arr2={
                {2,5,3,7},
                {8,22},
                {12,18,223}
        };

        //search in 2D
        int[] returnedArray=search2d(arr2,18);  //[row,column]
        System.out.println(Arrays.toString(returnedArray));
    }

    public static int search(int[] arr, int element){
        if (arr.length==0)
            return -1;
        for(int index=0;index<arr.length;index++)
        {
            if(arr[index]==element)
            {
                return index;
            }
        }
        return -1;
    }

    public static int max(int[] arr) {
        if (arr.length==0)
            return -1;
        int max=Integer.MIN_VALUE;
        for (int element :
                arr) {
            if(element>max)
                max=element;
        }
        return max;
    }

    public static int[] search2d(int[][] arr, int element){
        for(int row=0;row<arr.length;row++)
        {
            for (int col=0; col<arr[row].length;col++)
            {
                if(arr[row][col]==element)
                {
                    return new int[]{row+1,col+1};
                }
            }
        }

        return new int[]{-1,-1};
    }
}
