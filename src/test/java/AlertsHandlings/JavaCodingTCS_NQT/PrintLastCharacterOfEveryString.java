package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class PrintLastCharacterOfEveryString {

    public static void main(String[] args){

        List<String> names = Arrays.asList("java","python","selenium");

        names.stream().map(n->n.charAt(n.length()-1)).forEach(System.out::println);
    }
}
