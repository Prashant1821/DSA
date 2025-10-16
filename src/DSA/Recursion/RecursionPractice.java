package DSA.Recursion;

public class RecursionPractice {
    public static int count=0;
    public static int count2=0;
    public static void main(String[] args) {
        stepsToReduceNumToZero(9);
        System.out.println("Steps to reduce num to 0:"+count);

        int revNum = reverse(121);
        System.out.println("Reverse:"+revNum);

        System.out.println("Sum of digits:"+sumDigits(123));

        countZeros(4003009);
        System.out.println("Count of zeros:"+count2);
    }

    private static int countZeros(int num) {

        if(num%10==0)
            count2++;
        if(num%10==num)
            return  num;
        return countZeros(num/10);
    }

    private static int sumDigits(int num) {
        if(num%10==num)
            return num;

        return num%10+sumDigits(num/10);
    }

    private static int reverse(int num) {
        if(num%10==num)
            return num;

        return (int) (num%10*Math.pow(10,(int)Math.log10(num))+reverse(num/10));
    }

    private static void stepsToReduceNumToZero(int num) {
        if(num==0)
            return;
        count++;

        if(num%2==0)
            stepsToReduceNumToZero(num/2);
        else
            stepsToReduceNumToZero(num-1);
    }
}
