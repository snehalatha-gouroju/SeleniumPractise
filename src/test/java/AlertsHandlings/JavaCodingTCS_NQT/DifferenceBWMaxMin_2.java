package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class DifferenceBWMaxMin_2 {

    public static void main(String[] args){

        List<Integer> numbers = Arrays.asList(01,20,30,40,500);

        int max = numbers.stream().max(Integer::compareTo).orElseThrow();

        int min = numbers.stream().min(Integer::compareTo).orElseThrow();

        System.out.println(max - min);



    }
}
