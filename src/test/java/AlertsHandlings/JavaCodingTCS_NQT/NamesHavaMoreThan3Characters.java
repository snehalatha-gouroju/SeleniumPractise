package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;



    public class NamesHavaMoreThan3Characters {

        public static void main(String[] args) {

            List<String> names = Arrays.asList("html", "cyber", "python", "Selenium", "api");

            boolean result = names.stream().allMatch(n -> n.length() > 3);

            System.out.println(result);
        }
    }


