package Practice;

public class BubbleSortPractice {
    public static void main(String[] args) {
        int[] unsortedArray={5,4,3,1,2};
        bubbleSort(unsortedArray);
        for (int i :
                unsortedArray) {
            System.out.print(i+",");
        }
    }

    private static void bubbleSort(int[] unsortedArray) {

        for (int i=0;i<unsortedArray.length;i++)
        {
            boolean sortFlag=false;
            for (int j=0;j<unsortedArray.length-1;j++)
            {
                int temp=unsortedArray[j];
                if(unsortedArray[j]>unsortedArray[j+1])
                {
                    unsortedArray[j]=unsortedArray[j+1];
                    unsortedArray[j+1]=temp;
                    sortFlag=true;
                }
            }
            if(!sortFlag)
                break;
        }
    }
}
