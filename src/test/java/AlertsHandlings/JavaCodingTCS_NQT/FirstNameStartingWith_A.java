package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class FirstNameStartingWith_A {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Ram", "John", "Sneha", "Sita","Anjali","Anushaa");

        String result = names.stream().filter(n -> n.startsWith("A")).findFirst().orElse("Not found");

        System.out.println(result);
    }
}
