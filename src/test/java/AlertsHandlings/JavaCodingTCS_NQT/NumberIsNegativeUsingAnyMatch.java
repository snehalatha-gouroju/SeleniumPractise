package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class NumberIsNegativeUsingAnyMatch {

    public static void main(String[] args){

        List<Integer> numbers = Arrays.asList(10,20,-5,30,40);

        boolean result = numbers.stream().anyMatch(n -> n < 0);

        System.out.println(result);
    }
}
