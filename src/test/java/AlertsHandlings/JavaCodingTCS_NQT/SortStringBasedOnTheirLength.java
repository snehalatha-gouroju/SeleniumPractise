package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortStringBasedOnTheirLength {

    public static void main(String[] args){

        List<String> names= Arrays.asList("Selenium","Java","Python","TestNG");
        names.stream().sorted(Comparator.comparingInt(String::length)).forEach(System.out::println);


    }
}
