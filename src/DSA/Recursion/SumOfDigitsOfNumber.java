package DSA.Recursion;

public class SumOfDigitsOfNumber {
    public static void main(String[] args) {
        System.out.println(sumOfDigit(1234));
    }

    private static int sumOfDigit(int num) {
        if(num/10==num)
            return num;
        return num%10+sumOfDigit(num/10);
    }

}
