package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.List;

public class CountEven_Odd_Num {
    public static void main(String[] args){

        List<Integer> numbers= Arrays.asList(1,36,5,7,8,9,3,0,28,19,6,2);

        long even =numbers.stream().filter(n->n %2 == 0).count();

        long odd =numbers.stream().filter(n->n%2 !=0).count();

        System.out.println("Even count:" +even);

        System.out.println("Even count:" +odd);



    }


}
