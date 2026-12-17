package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class NumbersGreaterThanAvg {

    public static void main(String[] args){
        List<Integer> numbers= Arrays.asList(10,20,30,40,50);
        double average=numbers.stream().mapToInt(Integer::intValue).average().orElse(0);

        numbers.stream().filter(n->n>average).forEach(System.out::println);
    }
}
