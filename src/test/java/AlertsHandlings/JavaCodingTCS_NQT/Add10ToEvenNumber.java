package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class Add10ToEvenNumber {


    public static void main(String[] args){

        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8);

        numbers.stream().filter(n->n % 2 == 0).map(n->n+10).forEach(System.out::println);
    }
    }

