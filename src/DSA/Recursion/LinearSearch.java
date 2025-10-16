package DSA.Recursion;

import java.util.ArrayList;
import java.util.List;

public class LinearSearch {
    public static void main(String[] args) {
        System.out.println(linearSearch(new int[]{3,2,1,18,9},18));
        System.out.println(findAllIndex(new int[]{1,2,4,3,5,5,6},5,0,new ArrayList<Integer>()));

        //Find all indexes of a target without passing an empty result array list in parameter

        System.out.println(findAllIndexWithoutResultArray(new int[]{1,2,5,7,4,4,5},4,0));
    }

    private static ArrayList<Integer> findAllIndexWithoutResultArray(int[] array, int target, int index) {
        ArrayList<Integer> list=new ArrayList<>();
        if(index==array.length)
        {
            return list;
        }
        if(array[index]==target)
        {
            list.add(index);
        }

        ArrayList<Integer> resultArray = findAllIndexWithoutResultArray(array, target, index + 1);
        list.addAll(resultArray);
        return list;


    }

    private static ArrayList<Integer> findAllIndex(int[] array, int target, int index, ArrayList<Integer> resultList) {

        if(index==array.length)
        {
            return resultList;
        }
        if(array[index]==target)
        {
            resultList.add(index);
        }
        return findAllIndex(array,target,index+1,resultList);
    }

    private static int  linearSearch(int[] arr,int target) {
        int index=0;
        return helper(arr,target,index);
    }

    private static int helper(int[] arr, int target, int index) {
        if(index==arr.length)
            return -1;
        if(arr[index]==target)
        {
            return index;
        }
        return helper(arr,target,++index);
    }
}
