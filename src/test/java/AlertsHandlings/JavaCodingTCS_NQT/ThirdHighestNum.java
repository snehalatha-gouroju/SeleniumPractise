package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ThirdHighestNum {


    public static void main(String[] args){

        List <Integer> numbers = Arrays.asList(10,20,40,30,60,50);

        int result = numbers.stream().distinct().sorted(Comparator.reverseOrder()).skip(2).findFirst().orElseThrow();


        System.out.println(result);

    }
}
