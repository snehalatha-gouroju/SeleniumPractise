package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class FindNamesEndingWithA {

    public static void main(String[] args) {

        List<String> names = Arrays.asList("Sneha", "Ram", "Sita", "John");

        names.stream().filter(n -> n.endsWith("a")).forEach(System.out::println);
    }

}