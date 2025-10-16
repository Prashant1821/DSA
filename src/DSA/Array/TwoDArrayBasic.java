package DSA.Array;

import java.util.Arrays;
import java.util.Scanner;

public class TwoDArrayBasic {
    public static void main(String[] args) {

        int[][] arr2D=new int[3][2];

        Scanner input=new Scanner(System.in);

        System.out.println("Length of array:"+arr2D.length);

        System.out.println("Enter the contents of 2D array:");
        for (int i = 0; i < arr2D.length; i++) {
            for (int j = 0; j < arr2D[i].length; j++) {
                arr2D[i][j]=input.nextInt();
            }
        }

        System.out.println("Your 2D array:");
        for (int i = 0; i < arr2D.length; i++) {
            System.out.println(Arrays.toString(arr2D[i]));
        }

        System.out.println("Your 2D array using for each:");
        for (int[] arr : arr2D) {
            System.out.println(Arrays.toString(arr));
        }

        System.out.println("Print dynamic array:");
        int[][] arr={
                {1,2},
                {3,4,5,6},
                {7,8,9,4,6,7}
        };

        for (int i = 0; i < arr.length; i++) {
            System.out.println(Arrays.toString(arr[i]));
        }

    }
}
