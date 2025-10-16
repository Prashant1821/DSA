package DSA.LinearSeach;

public class LinearSearchBasic {
    public static void main(String[] args) {
        int[] array={4,5,6,7};
        int index=search(array,7);
        System.out.println("Index:"+index);
    }

    private static int search(int[] array, int element) {
        for (int i = 0; i < array.length; i++) {
            if(array[i]==element)
                return i;
        }
        return -1;
    }
}
