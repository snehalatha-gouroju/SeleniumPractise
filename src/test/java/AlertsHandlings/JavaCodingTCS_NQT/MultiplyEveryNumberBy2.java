package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class MultiplyEveryNumberBy2 {

    public static void main(String[] args){

        List<Integer> numbers = Arrays.asList(2,4,6,8);

        numbers.stream().map(n->n*2).forEach(System.out::println);
    }
}
