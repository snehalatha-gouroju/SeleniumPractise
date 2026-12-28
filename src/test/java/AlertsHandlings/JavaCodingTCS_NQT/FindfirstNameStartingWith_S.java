package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class FindfirstNameStartingWith_S {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Ram", "John", "Sneha", "Sita");

        String result = names.stream().filter(n -> n.startsWith("S")).findFirst().orElse("Not found");

        System.out.println(result);
    }
}
