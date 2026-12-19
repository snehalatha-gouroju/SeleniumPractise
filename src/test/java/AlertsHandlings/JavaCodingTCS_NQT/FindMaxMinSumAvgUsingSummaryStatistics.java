package AlertsHandlings.JavaCodingTCS_NQT;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;

public class FindMaxMinSumAvgUsingSummaryStatistics {

    public static void main(String[] args){

        List<Integer> numbers = Arrays.asList(10,20,30,40,50);

        IntSummaryStatistics result = numbers.stream().mapToInt(Integer::intValue).summaryStatistics();

        System.out.println("Maximum: " + result.getMax());

        System.out.println("Minimum: " + result.getMin());

        System.out.println("Sum: " +result.getSum());

        System.out.println("Average: " + result.getAverage());
    }
}
