package DSA.SortingAlgos;

import java.util.Scanner;

/*In Bubble Sort algorithm,

        traverse from left and compare adjacent elements and the higher one is placed at right side.
        In this way, the largest element is moved to the rightmost end at first.
        This process is then continued to find the second largest and place it and so on until the data is sorted.*/
public class BubbleSortBasic {

    public static void bubbleSort(int[] arr1)
    {
        for(int i=0;i<arr1.length;i++)
        {
            boolean swapFlag=false;
            for (int j=0;j<arr1.length-i-1;j++)
            {
                int temp=arr1[j];
                if(arr1[j]>arr1[j+1])
                {
                    arr1[j]=arr1[j+1];
                    arr1[j+1]=temp;
                    swapFlag=true;
                }
            }
            if(!swapFlag) //We are going to break outer loop if swap dont happen, coz it will mean that array is already sorted
                break;
        }
    }

    public static void main(String[] args) {
        int[] arr1=new int[5];
        System.out.println("\n Enter content of 1d array");
        Scanner input=new Scanner(System.in);

        for(int i=0;i<arr1.length;i++)
        {
            arr1[i]=input.nextInt();
        }
        System.out.println("Array Content:");
        for (int element:arr1)
        {
            System.out.print(element+" ");
        }

        bubbleSort(arr1);

        System.out.println("Array Content after bubble sort:");
        for (int element:arr1)
        {
            System.out.print(element+" ");
        }
    }
}
