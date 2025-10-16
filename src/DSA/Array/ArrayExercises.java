package DSA.Array;

import java.util.Arrays;

public class ArrayExercises {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5};
        System.out.println("Array in beginning:"+ Arrays.toString(arr));
        swap(arr,1,3);
        System.out.println("Array after swap:"+ Arrays.toString(arr));
        int maximum=max(arr);
        System.out.println("Max in array:"+maximum);

        reverse(arr);
        System.out.println("Array after 1st reverse:"+ Arrays.toString(arr));

        printArray(new int[]{1,2,3});
    }


    public static void printArray(int[] arr)
    {
        System.out.println(arr.length);
    }

    private static void reverse(int[] arr) {
        int start=0;
        int end=arr.length-1;
        while (start<end)
        {
            swap(arr,start,end);
            start++;
            end--;
        }
    }



    private static int max(int[] arr) {
        if (arr.length==0)
            return Integer.MIN_VALUE;
        int max=arr[0];
        for (int i = 1; i < arr.length; i++) {
            if(arr[i]>max)
                max=arr[i];
        }
        return max;
    }

    private static void swap(int[] arr, int i, int i1) {
        int temp=arr[i];
        arr[i]=arr[i1];
        arr[i1]=temp;
    }
}
