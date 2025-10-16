package DSA.BinarySearch;

public class Basic {
    public static void main(String[] args) {
        int[] array={-18,-8,-2,0,6,8,9,14,28,36,45};
        System.out.println("Index of target:"+binarySearch(array,14));
    }

    private static int binarySearch(int[] array, int target) {
        int start=0;
        int end=array.length-1;
        while (start<=end)
        {
            int mid=start+((end-start)/2);
            if(target>array[mid])
            {
                start=mid+1;
            }
            else if(target<array[mid])
            {
                end=mid-1;
            }
            else
            {
                return mid;
            }
        }
        return -1;
    }
}
