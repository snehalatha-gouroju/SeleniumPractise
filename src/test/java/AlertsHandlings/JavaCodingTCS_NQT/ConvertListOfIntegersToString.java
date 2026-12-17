package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConvertListOfIntegersToString {

    public static void main(String[] args){

        List<Integer> numbers= Arrays.asList(10,20,30,40);

        List<String> result=numbers.stream().map(n->String.valueOf(n)).collect(Collectors.toList());

        System.out.println(result);
    }
}
