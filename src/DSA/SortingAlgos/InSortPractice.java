package DSA.SortingAlgos;

public class InSortPractice {
    public static void main(String[] args) {
        int[] unsortedArray={5,4,3,2,1};
        insertionSort(unsortedArray);
        System.out.println("Now sorted array:");
        for (int element :
                unsortedArray) {
            System.out.println(element);
        }
    }

    private static void insertionSort(int[] unsortedArray) {
        for (int i=0; i<unsortedArray.length-1;i++)
        {
            int j=i+1;
            while (j>0 &&  unsortedArray[j-1]>unsortedArray[j])
            {
                int temp=unsortedArray[j-1];
                unsortedArray[j-1]=unsortedArray[j];
                unsortedArray[j]=temp;
                j--;
            }
        }
    }
}
