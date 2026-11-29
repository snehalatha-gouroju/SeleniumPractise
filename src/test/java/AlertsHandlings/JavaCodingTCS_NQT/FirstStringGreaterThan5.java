package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class FirstStringGreaterThan5 {


    public static void main(String[] args){

        List<String> names = Arrays.asList("Selenium" ,"Java","Python","c","dot net");

        String result = names.stream().filter(n->n.length()>5).findFirst().orElse("Not Found");

        System.out.println(result);


    }
}
