package DSA.Recursion;

import java.util.ArrayList;

public class LinearSearchPractice {
    public static int index=0;
    public static void main(String[] args) {
        System.out.println(linearSearch(new int[]{3,2,1,18,9},18));
       System.out.println(findAllIndex(new int[]{1,2,4,3,5,5,6},5,0,new ArrayList<Integer>()));
    }

    private static ArrayList<Integer> findAllIndex(int[] numArray, int num, int index, ArrayList<Integer> indexList) {
        if(index==numArray.length)
            return indexList;
        if(numArray.length==0)
            return indexList;
        if(numArray[index]==num)
            indexList.add(index);

        return findAllIndex(numArray,num,index++,indexList);

    }


    private static int linearSearch(int[] numArray, int num) {
        if(numArray.length==0)
            return -1;
        if(numArray[index]==num)
            return index;
        index++;
        return linearSearch(numArray,num);
    }
}
