package DSA.SortingAlgos;

import java.util.Arrays;

public class QuickSort {
    public static void main(String[] args) {
        int[] arr = {8, 3, 1, 7, 0, 10, 2};
        quickSort(arr, 0, arr.length - 1);
        System.out.println(Arrays.toString(arr));
    }

    private static void quickSort(int[] arr, int low, int high) {
        if(low>=high)
            return;
        int i=low;
        for (int j=low;j<=high-1;j++)
        {
            if(arr[j]<arr[high])
            {
                swap(arr,j,i);
                i++;
            }
        }
        swap(arr,i,high);
        quickSort(arr,low,i-1);
        quickSort(arr,i+1,high);
    }

    private static void swap(int[] arr, int src, int target)
    {
        int temp=arr[src];
        arr[src]=arr[target];
        arr[target]=temp;
    }
}
