package DSA.Array;

public class EvenNoOfDigits {
    public static void main(String[] args) {
        int num=325;
        int div=num/10;
        System.out.println(div);
        int[] nums={12,325,-2,6,8798,889889,400};
        System.out.println("Ans:"+evenNoOfDigitsCount(nums));
    }

    private static int evenNoOfDigitsCount(int[] nums) {
        if(nums.length==0)
            return -1;
        int count=0;
        for (int num :nums) {
            if(num<0)
                num=num*-1;
            int noOfDigits=0;
            //my way 1
            /*String s = String.valueOf(num);
            for (char c :s.toCharArray()) {
                noOfDigits++;
            }*/
            //my way2
            /*int temp=num;
            while (temp>0)
            {
                temp=temp/10;
                noOfDigits++;
            }*/

            //Optimized solution
            noOfDigits=(int)Math.log10(num)+1;
            if(noOfDigits%2==0)
                count++;
        }
        return count;
    }
}
