package DSA.BinarySearch;

//Ceiling is the smallest no in array that is greater than or equal to target no
//Approach will be:
// 1. Find elements greater than the target
// 2. Find smallest of those elements
public class CeilingOfANumber {
    public static void main(String[] args) {
        int[] array={2,3,5,9,14,16,18};

        System.out.println("Ceiling is:"+ceiling(array,15));
    }

    private static int ceiling(int[] array, int target) {
        int start=0;
        int end=array.length-1;
        if(array.length==0)
            return -1;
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
                return array[mid];
            }
        }
        return array[start];

    }
}
