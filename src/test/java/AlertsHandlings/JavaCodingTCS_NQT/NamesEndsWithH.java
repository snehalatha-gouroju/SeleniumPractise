package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class NamesEndsWithH {

    public static void main(String[] args){

        List<String> names= Arrays.asList("Sneh","Ramh","Sita","John","sujath");

        names.stream().filter(n->n.endsWith("h")).forEach(System.out::println);

    }
}
