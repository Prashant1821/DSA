package DSA.Recursion;

//Find array is sorted or not
public class SortedArray {
    public static void main(String[] args) {
        int[] arr={1,2,3,3,3,2,1};
        System.out.println(isArraySorted(arr));

    }

    private static boolean isArraySorted(int[] arr) {
            int start=0;
            int end=1;

            return helper(arr,start,end);
    }

    private static boolean helper(int[] arr, int start, int end) {
        if(end==arr.length)
            return true;
        if(arr[end]>=arr[start])
        {
            start++;
            end++;
        }
        else {
            return false;
        }
        return helper(arr,start,end);
    }

}
