package DSA.Recursion;

public class Palindrome {
    public static void main(String[] args) {
        System.out.println(isPalindrome(123421));
    }

    private static boolean isPalindrome(int num) {
        if(num==reverse(num))
            return true;
        return false;
    }

    private static int reverse(int num) {
        if(num%10==num)
            return num;

        return (int) (num%10*Math.pow(10,(int)Math.log10(num))+reverse(num/10));
    }
}
