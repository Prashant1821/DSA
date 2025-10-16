package DSA.SortingAlgos;

public class SelSortPractice {
    public static void main(String[] args) {
        int[] unsortedArray={5,4,3,2,1};
        selectionSort(unsortedArray);
        System.out.println("Now sorted array using selection sort:");
        for (int element :
                unsortedArray) {
            System.out.println(element);
        }
    }

    private static void selectionSort(int[] unsortedArray) {
        for (int i=0; i<unsortedArray.length-1;i++)
        {
            int startIndex=i;
            int endIndex=unsortedArray.length-1;
            int minElementIndex=minElementIndexInRange(unsortedArray,startIndex,endIndex);
            int temp=unsortedArray[minElementIndex];
            unsortedArray[minElementIndex]=unsortedArray[startIndex];
            unsortedArray[startIndex]=temp;
        }
    }

    private static int minElementIndexInRange(int[] unsortedArray, int startIndex, int endIndex) {
        int min=unsortedArray[startIndex];
        int minIndex=startIndex;
        for (int i=startIndex+1;i<=endIndex;i++)
        {
            if(unsortedArray[i]<min) {
                min = unsortedArray[i];
                minIndex=i;
            }
        }
        return minIndex;
    }
}
