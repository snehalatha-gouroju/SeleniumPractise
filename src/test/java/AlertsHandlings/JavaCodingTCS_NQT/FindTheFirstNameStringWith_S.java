package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class FindTheFirstNameStringWith_S {

    public static void main(String[] args){

        List<String> names = Arrays.asList("Ram","john","sita");

        String result = names.stream().filter(n->n.startsWith("S")).findFirst().orElse("Not Found");

        System.out.println(result);
    }

}
