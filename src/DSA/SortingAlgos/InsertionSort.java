package DSA.SortingAlgos;

import java.util.Arrays;

//Insertion sort is a simple sorting algorithm that works similar to the way you sort playing cards in your hands
public class InsertionSort {
    public static void main(String[] args) {
        int[] array={5,4,8,2,1};


        insertionSort(array);

        System.out.println("After Sorting\n"+ Arrays.toString(array));
    }

    private static void insertionSort(int[] array) {
        for (int i = 0; i < array.length - 1; i++) {
            /*int j=i+1;
            while (j>0 && array[j-1]>array[j])
            {
                int temp=array[j];
                array[j]=array[j-1];
                array[j-1]=temp;
                j=j-1;
            }*/

            for (int j = i+1; j >0 ; j--) {
                if(array[j-1]>array[j])
                {
                    int temp=array[j];
                    array[j]=array[j-1];
                    array[j-1]=temp;
                }
                else
                    break;  //If elements on the left is smaller, then we'll break coz in that case the left sub-array will already be sorted
            }
        }
    }
}
