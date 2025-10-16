package Practice;

public class SelectionSortPractice {
    public static void main(String[] args) {
        int[] unsortedArray={5,4,3,1,2};
        selectionSort(unsortedArray);
        for (int i :
                unsortedArray) {
            System.out.print(i+",");
        }
    }

    private static void selectionSort(int[] unsortedArray) {
        for (int i=0;i<unsortedArray.length;i++)
        {
            int minElementIndexInArray = minElementInArray(unsortedArray,i);
            int temp=unsortedArray[i];
            unsortedArray[i]=unsortedArray[minElementIndexInArray];
            unsortedArray[minElementIndexInArray]=temp;
        }
    }

    private static int minElementInArray(int[] unsortedArray, int start) {
        int min=unsortedArray[start];
        int minIndex=start;
        for (int i=start;i<unsortedArray.length;i++) {
            if (unsortedArray[i] < min)
            {
                minIndex=i;
                min=unsortedArray[i];
            }
        }
        return minIndex;
    }
}
