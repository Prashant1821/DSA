package DSA.Recursion;

public class ReverseNumber {
    public static void main(String[] args) {
        System.out.println(reverse(12350));
        reverse2(1234);
        System.out.println(sum);
    }

    //my way
    private static int reverse(int num) {

        if(num%10==num) {
            return num;
        }
        return (int) (num%10*Math.pow(10,(int)Math.log10(num))+reverse(num/10));
    }

   //kunal's
    static int sum=0;
    private static void reverse2(int num) {
        if(num==0) {
            return;
        }
        int rem=num%10;
        sum=sum*10+rem;
        reverse2(num/10);
    }


}
