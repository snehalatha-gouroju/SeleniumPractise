package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class SumOfNumbersDivisibleBy_3 {

    public static void main(String[] args){

        List<Integer> numbers= Arrays.asList(3,4,5,6,9,12,15);

        int sum=numbers.stream().filter(n->n%3==0).mapToInt(Integer::intValue).sum();

        System.out.println(sum);
    }
}
