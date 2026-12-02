package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class ShortestString {

    public static void main(String[] args){

        List<String> names= Arrays.asList("java","pytho","selenium","testng");

        String shortest = names.stream().min(Comparator.comparingInt(String::length)).orElse("");


        System.out.println(shortest);
    }
}
