package DSA.BinarySearch;

public class OrderAgnosticBinarySearch {

    public static void main(String[] args) {
        int[] array={45,40,33,24,18,13,7,1,-4,-8,-17,-28,-59};
        System.out.println("Index of target:"+orderAgBinarySearch(array,18));
    }

    //We dont know sorting order of array
    private static int orderAgBinarySearch(int[] array, int target) {
        int start=0;
        int end=array.length-1;
        boolean isAscending=array[end]>array[start];

        while (start<=end) {
            int mid=start+((end-start)/2);
            if(target==array[mid])
                return mid;
            if (isAscending) {
                if(target>array[mid])
                {
                    start=mid+1;
                }
                else if(target<array[mid])
                {
                    end=mid-1;
                }
            }
            else
            {
                if(target>array[mid])
                {
                    end=mid-1;
                }
                else if(target<array[mid])
                {
                    start=mid+1;
                }
            }
        }
        return -1;

    }
}
