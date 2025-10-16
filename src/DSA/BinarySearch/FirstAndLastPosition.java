package DSA.BinarySearch;

import java.util.Arrays;

public class FirstAndLastPosition {
    public static void main(String[] args) {
        int[] numbers={5,7,7,7,7,8,8,9,9,9};

        System.out.println("First and last index are:"+ Arrays.toString(firstAndLast(numbers,7)));
    }

    private static int[] firstAndLast(int[] numbers, int target) {
        int[] ans={-1,-1};


        int start=search(numbers, target,true);
        int end=search(numbers, target,false);
        ans[0]=start;
        ans[1]=end;
        return ans;
    }

    private static int search(int[] numbers, int target, boolean startIndexFlag) {
        int start=0;
        int end=numbers.length-1;

        int ans=-1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target>numbers[mid]) //greater than or equal as we are not comparing equal element and returning we have to always return larger element than target
            {
                start = mid + 1;
            } else if (target<numbers[mid]) {
                end = mid - 1;
            }
            else
            {
               ans=mid;
               if (startIndexFlag)
                   end=mid-1;
               else
                   start=mid+1;
            }
        }

        return ans;
    }
}
