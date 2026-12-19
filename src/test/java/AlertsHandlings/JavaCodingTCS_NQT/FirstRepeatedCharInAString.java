package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.HashSet;
import java.util.Set;

public class FirstRepeatedCharInAString {

    public static void main(String[] args){

        String name="Programming";

        Set<Character> seen=new HashSet<>();

        Character result = name.chars().mapToObj(c->(char)c).filter(c->!seen.add(c)).findFirst().orElse(null);

        System.out.println(result);

    }
}
