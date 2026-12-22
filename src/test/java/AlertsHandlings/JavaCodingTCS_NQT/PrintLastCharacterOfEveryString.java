package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;




public class PrintLastCharacterOfEveryString {

    public static void main(String[] args){


        List<String> names=Arrays.asList("sneha","swapna","sandhya","panddu");


        names.stream().map(name->name.charAt(name.length()-1)).forEach(System.out::println);

    }


}
