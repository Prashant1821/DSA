package Practice;

public class InsertionSortPractice {
    public static void main(String[] args) {
        int[] unsortedArray={5,4,3,1,2};

        insertionSort(unsortedArray);
        for (int i :
                unsortedArray) {
            System.out.print(i+",");
        }
    }

    private static void insertionSort(int[] unsortedArray) {
        for (int i=0;i<unsortedArray.length-1;i++)
        {
            for(int j=i;j>=0;j--)
            {
                    if (unsortedArray[j]>unsortedArray[j+1])
                    {
                        int temp=unsortedArray[j];
                        unsortedArray[j]=unsortedArray[j+1];
                        unsortedArray[j+1]=temp;
                    }
            }
        }
    }
}
