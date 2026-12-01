package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class JoinAllStringWithCommas {

    public static void main(String[] args){

        List<String> names= Arrays.asList("java","python","selenium");

        String result=names.stream().collect(Collectors.joining(","));

        System.out.println(result);
    }
}
