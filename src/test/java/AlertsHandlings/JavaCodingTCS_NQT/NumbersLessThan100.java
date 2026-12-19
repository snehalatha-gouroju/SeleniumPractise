package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class NumbersLessThan100 {

    public static void main(String[] args){

        List<Integer> numbers= Arrays.asList(50,120,150,80,200,68);
        numbers.stream().filter(n->n < 100).forEach(System.out::println);

    }
}
