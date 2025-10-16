package DSA.BinarySearch;

public class FloorOfANumber {
    public static void main(String[] args) {
        int[] array={2,3,5,9,14,16,18};

        System.out.println("Ceiling is:"+floor(array,15));
    }

    private static int floor(int[] array, int target) {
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
        return array[end];
    }
}
