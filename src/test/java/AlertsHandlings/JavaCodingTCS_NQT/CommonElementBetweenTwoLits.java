package AlertsHandlings.JavaCodingTCS_NQT;

import org.openqa.selenium.internal.FindsByLinkText;

import java.util.Arrays;
import java.util.List;

public class CommonElementBetweenTwoLits {
    public static void main(String[] args){

        List<Integer> list1= Arrays.asList(10,20,30,40);
        List<Integer> list2=Arrays.asList(20,40,50,60);

        list1.stream().filter(list2::contains).distinct().forEach(System.out::println);
    }
}
