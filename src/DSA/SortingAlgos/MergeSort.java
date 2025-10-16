package DSA.SortingAlgos;

import java.util.Arrays;

public class MergeSort {
    public static void main(String[] args) {
        int[] arr = {8, 3, 1, 7, 0, 10, 2};
        int[] mergeSortArray = mergeSort(arr);
        System.out.println(Arrays.toString(mergeSortArray));
    }

    private static int[] mergeSort(int[] arr) {
        if(arr.length<=1)
            return arr;
        int mid=arr.length/2;
        int[] leftSubArray = mergeSort(Arrays.copyOfRange(arr, 0, mid));
        int[] rightSubArray = mergeSort(Arrays.copyOfRange(arr, mid, arr.length));
        return merge(leftSubArray,rightSubArray);

    }

    private static int[] merge(int[] leftSubArray, int[] rightSubArray) {
        int[] tempArray=new int[leftSubArray.length+rightSubArray.length];
        int i=0;
        int j=0;
        int k=0;
        while (i<leftSubArray.length && j<rightSubArray.length)
        {
            if(leftSubArray[i]<rightSubArray[j])
            {
                tempArray[k]=leftSubArray[i];
                i++;
            }
            else
            {
                tempArray[k]=rightSubArray[j];
                j++;
            }
            k++;
        }
        while (i<leftSubArray.length)
        {
            tempArray[k]=leftSubArray[i];
            i++;
            k++;
        }
        while (j<rightSubArray.length)
        {
            tempArray[k]=rightSubArray[j];
            j++;
            k++;
        }
        return tempArray;
    }
}
