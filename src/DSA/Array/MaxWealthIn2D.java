package DSA.Array;

public class MaxWealthIn2D {
    public static void main(String[] args) {
        int[][] accounts={
                {1,2,3},
                {3,2,1,4}
        };

        System.out.println("Max Wealth:"+maxWealth(accounts));
    }

    private static int maxWealth(int[][] accounts) {
        if (accounts.length==0)
            return -1;
        int max=0;
        for (int[] person :
                accounts) {
            int totalAmount=0;
            for (int amount :
                    person) {
                totalAmount+=amount;
            }
            if(totalAmount>max)
                max=totalAmount;
        }

            return max;
    }
}
