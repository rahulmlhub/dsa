import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<String> list1 = Arrays.asList("A", "B", "C");
        List<String> list2 = Arrays.asList("B", "C", "D", "E");

        Stream.concat(list1.stream(), list2.stream()).distinct().toList();


        String str = "abchkhk";

//        Arrays.stream(str.split("")).collect()

        Map<Character, Long> freq =
                str.chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(
                                Function.identity(),
                                Collectors.counting()
                        ));

        System.out.println(freq);


    }


    static int maxSubArray(int[] num) {
        int maxSum = Integer.MIN_VALUE;
        int curSum = 0;
        for (int val : num) {
            curSum += val;
            maxSum = Math.max(maxSum, curSum);
            if (curSum < 0) curSum = 0;
        }
        return maxSum;
    }
}
