package DSA.Recursion;

import java.util.ArrayList;
import java.util.List;

public class Fibonacci {
    public static int count=0;
    public static int count2=2;
    public static int sum=0;
    public static void main(String[] args) {
        //count++;
        //System.out.println(count+" element:"+0);
        List<Integer> fiboList=new ArrayList<>();
        //fiboList.add(0);
        fiboSeries(0,1,8,fiboList);
        System.out.println("Final fibonacci list for 8 elements:"+fiboList);



        int n1=0;
        int n2=1;
        sum=n1+n2;
        fiboSum(8, n1,n2);
        System.out.println("Sum:"+sum);
    }

    private static void fiboSum(int uptoElement,  int prev, int next) {
        count2++;
        if(count2>uptoElement)
            return;

        int temp=prev;
        prev=next;
        next=temp+next;
        sum+=next;
        fiboSum(8,prev,next);
    }

    private static void fiboSeries(int prev, int next,int last,List<Integer> resultList) {
        count++;
        if(count==last+1)
            return;
        resultList.add(prev);
        System.out.println(count+" element:"+prev);
        int temp=prev;
        prev=next;
        next=temp+next;
        fiboSeries(prev,next,last,resultList);
    }
}
