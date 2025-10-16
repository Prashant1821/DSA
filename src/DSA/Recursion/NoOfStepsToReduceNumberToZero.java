package DSA.Recursion;

public class NoOfStepsToReduceNumberToZero {

    public static void main(String[] args) {
        System.out.println(steps(8));
    }

    private static int steps(int num) {
        int count=0;
        return helper(num,count);
    }

    private static int helper(int num, int count) {
        if (num==0)
            return count;
        if(num%2==0)
            return helper(num/2,++count);
        else
            return helper(num-1,++count);
    }
}
