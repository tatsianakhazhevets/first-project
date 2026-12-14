package no_more_manual_level_up_automation.practice_seven.collections.array_list;

import java.util.ArrayList;
import java.util.List;

public class Task4 {

    private final List<Integer> numbers = new ArrayList<>(List.of(4, 8, 2, 6, 5));

    private int sum() {
        int sum = 0;

        for (int num : numbers) {
            sum += num;
        }

        return sum;
    }

    public void printSumValue() {
        System.out.println("ArrayList Task 4 -> Print integers sum:");
        System.out.println(sum());
    }
}

class Task4Demo {
    public static void main(String[] args) {
        Task4 task4 = new Task4();
        task4.printSumValue();
    }
}