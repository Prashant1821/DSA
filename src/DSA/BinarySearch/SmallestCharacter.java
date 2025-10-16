package DSA.BinarySearch;

//Find the smallest character larger than target. We dont have to return the same element
public class SmallestCharacter {
    public static void main(String[] args) {
        char[] array = {'c', 'f', 'j'};
        //System.out.println(Character.getNumericValue());
        System.out.println("Smallest char is:" + smallestChar(array, 'j'));
    }

    //My solution
    private static char smallestChar(char[] array, char target) {
        int start = 0;
        int end = array.length - 1;

        //Letters are being wrapped around if target is last or greater than last element
        if(target>=array[end])
        {
            return array[start];
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target>=array[mid]) //greater than or equal as we are not comparing equal element and returning we have to always return larger element than target
            {
                start = mid + 1;
            } else if (target<array[mid]) {
                end = mid - 1;
            }
        }
        return array[start];
    }

    //Kunal's solution
    private static char smallestChar2(char[] array, char target) {
        int start = 0;
        int end = array.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (target>=array[mid])
            {
                start = mid + 1;
            } else if (target<array[mid]) {
                end = mid - 1;
            }
        }
        //if start reaches 4 then 4%4 will be 0 else the same no
        return array[start%array.length];
    }
}
