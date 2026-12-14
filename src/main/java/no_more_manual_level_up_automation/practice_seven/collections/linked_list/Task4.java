package no_more_manual_level_up_automation.practice_seven.collections.linked_list;

import java.util.LinkedList;
import java.util.List;

public class Task4 {

    private final List<Integer> numbers = new LinkedList<>(List.of(1, 4, 5, 10, 8));

    private int sumNumbers() {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }

    public void printResult() {
        System.out.println("LinkedList Task 4 -> Print sum result: " + sumNumbers());
    }
}

class Task4demo {
    public static void main(String[] args) {
        Task4 task4 = new Task4();
        task4.printResult();
    }
}