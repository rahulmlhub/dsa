package java8;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test {

    public static void main(String[] args) {
        List<Order> list = new ArrayList<>();

        Double reduce = list.stream().filter(Order::isComplete).map(Order::getAmount).reduce(0.0, (a, b) -> a + b);
        double sum = list.stream().filter(Order::isComplete).mapToDouble(Order::getAmount).sum();

        Map<Integer, Double> collect = list.stream().collect(Collectors.toMap(Order::getId, Order::getAmount));

        Map<Integer, DoubleSummaryStatistics> collect1 = list.stream().collect(Collectors.groupingBy(x -> x.getId(), Collectors.summarizingDouble(Order::getAmount)));


        boolean b = list.stream().allMatch(Order::isComplete);


    }


    class Order {
        private int id;
        private boolean isComplete;
        private double amount;

        public int getId() {
            return id;
        }

        public void setId(int id) {
            this.id = id;
        }

        public boolean isComplete() {
            return isComplete;
        }

        public void setComplete(boolean complete) {
            isComplete = complete;
        }

        public double getAmount() {
            return amount;
        }

        public void setAmount(double amount) {
            this.amount = amount;
        }
    }
}