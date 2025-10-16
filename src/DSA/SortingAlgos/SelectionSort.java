package DSA.SortingAlgos;

import java.util.Arrays;

public class SelectionSort {
    //Selection sort is a simple and efficient sorting algorithm that works by repeatedly selecting
    // the smallest (or largest) element from the unsorted portion of the list and moving it to the sorted portion of the list.
    public static void selectionSort(int[] arr)
    {
        for (int i=0;i<arr.length;i++)
        {
            //We are finding last index before coz after selecting our highest element we'll place it there
            int lastIndex=arr.length-i-1;

            //We are finding index of the highest element
            int maxElementIndex=getMaxElementIndex(arr, 0,lastIndex);

            //Now we will put our highest element to that last index by swapping
            int temp=arr[lastIndex];
            arr[lastIndex]=arr[maxElementIndex];
            arr[maxElementIndex]=temp;
        }
    }
    public static  int getMaxElementIndex(int[] array,int start,int lastIndex)
    {
        int max=start;
        for (int i = start; i <=lastIndex; i++) {
            if(array[i]>array[max])
            {
                max=i;
            }
        }
        return max;
    }
    public static void main(String[] args) {
        int[] array={2,4,3,1,5};

        selectionSort(array);

        System.out.println("After Sorting\n"+ Arrays.toString(array));
    }
}
