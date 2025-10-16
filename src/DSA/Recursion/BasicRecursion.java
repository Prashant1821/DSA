package DSA.Recursion;

//Print 5 numbers
public class BasicRecursion {
    public static void main(String[] args) {
        System.out.println(5>5?"a":"b");

        printFiveNums(1);
    }

    private static void printFiveNums(int n) {
        System.out.println(n);
        if (n == 5) {
            return;
        }

        //This is called tail recursion as this the last statement function call and in fibonacci problem we were adding function call and then returning so its not tail recursin
        printFiveNums(n+1);
    }
}
