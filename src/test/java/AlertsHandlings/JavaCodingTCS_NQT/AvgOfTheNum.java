package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class AvgOfTheNum {

    public static void main(String[] args){

        List<Integer> numbers = Arrays.asList(100,120,30,40,510);

        double average =numbers.stream().mapToInt(Integer::intValue).average().orElse(0.0);


        System.out.println("Average = " +average);
    }
}
