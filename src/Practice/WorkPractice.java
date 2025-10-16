package Practice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class WorkPractice {
    public static void main(String[] args) {
        int num=1234321;
        double numOfDigits = Math.log10(num)+1;
        double powered = Math.pow(10, numOfDigits);
        System.out.println((int)numOfDigits);
        System.out.println(powered);




    }
}
