package DSA.SortingAlgos;

public class BblSortPractice {
    public static void main(String[] args) {
        int[] unsortedArray={5,4,3,2,1};
        bubbleSort(unsortedArray);
        System.out.println("Now sorted array using bubble sort:");
        for (int element :
                unsortedArray) {
            System.out.println(element);
        }
    }

    private static void bubbleSort(int[] unsortedArray) {
        for (int i=0;i<unsortedArray.length;i++)
        {
            boolean swapFlag=false;
            for (int j=0;j<unsortedArray.length-i-1;j++)
            {
                if(unsortedArray[j]>unsortedArray[j+1])
                {
                    int temp=unsortedArray[j];
                    unsortedArray[j]=unsortedArray[j+1];
                    unsortedArray[j+1]=temp;
                    swapFlag=true;
                }
            }
            if(!swapFlag)
                break;
        }
    }
}
