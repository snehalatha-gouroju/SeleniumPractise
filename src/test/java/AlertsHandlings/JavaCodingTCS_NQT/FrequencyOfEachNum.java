package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FrequencyOfEachNum {

    public static void main(String[] args){

        List<Integer> numbers= Arrays.asList(10,20,10,30,20,10);

        Map<Integer , Long> result=numbers.stream().collect(Collectors.groupingBy(n->n ,Collectors.counting()));

        System.out.println(result);




    }
}
