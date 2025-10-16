package DSA.SortingAlgos;

import java.util.Arrays;

public class MergeSortInline {
    public static void main(String[] args) {
        int[] arr = {5,4,3,2,1};
        mergeSort(arr,0, arr.length-1);
        System.out.println(Arrays.toString(arr));
    }

    private static void mergeSort(int[] arr,int start, int end) {
        if(start>=end)
            return;
        int mid=start+(end-start)/2;
        mergeSort(arr,start,mid);
        mergeSort(arr,mid+1,end);
        merge(arr,start,mid,end);
    }

    private static void merge(int[] arr, int start, int mid, int end) {
        int[] temp=new int[end-start+1];
        int i=start;
        int j=mid+1;
        int k=0;
        while (i<=mid && j<=end)
        {
            if(arr[i]<arr[j])
            {
                temp[k]=arr[i];
                i++;
            }
            else
            {
                temp[k]=arr[j];
                j++;
            }
            k++;
        }

        while (i<=mid)
        {
            temp[k]=arr[i];
            i++;
            k++;
        }
        while (j<=end)
        {
            temp[k]=arr[j];
            j++;
            k++;
        }
        for (int l=0;l<temp.length;l++)
        {
            arr[start+l]=temp[l];
        }
    }
}
