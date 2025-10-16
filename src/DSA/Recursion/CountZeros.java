package DSA.Recursion;

public class CountZeros {
    public static void main(String[] args) {
        countZeros(2010308);
        System.out.println("No of zeros:"+count);
        System.out.println("No of zeros other way:"+countZeros2(2010308));
        int size=(int)Math.log10(2010308)+1;
        System.out.println("size:"+size);
    }

    static int count=0;
    private static int countZeros(int num) {
        if(num%10==0)
            count++;
        if(num%10==num)
            return num;
        return countZeros(num/10);
    }

    private static int countZeros2(int num) {

        if(num%10==num && num%10!=0)
            return 0;
        return num%10==0?1+countZeros2(num/10):countZeros2(num/10);
    }
}
