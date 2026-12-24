package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class FindSecondSmallestNumber {

    public static void main(String[] args){

        List<Integer> numbers  = Arrays.asList(50,20,10,40,30);

        int result = numbers.stream().distinct().skip(1).findFirst().orElseThrow();

        System.out.println(result);
    }
}
