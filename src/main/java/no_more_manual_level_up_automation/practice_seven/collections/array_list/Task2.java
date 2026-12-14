package no_more_manual_level_up_automation.practice_seven.collections.array_list;

import java.util.ArrayList;
import java.util.List;

public class Task2 {

    private final List<Integer> numbers = new ArrayList<>(List.of(-1, 7, 4, -6, 99, 100, 0));

    public void printEvenNumbers() {
        System.out.println("ArrayList Task 2 -> Print only even numbers:");
        for (int num : numbers) {
            if (num % 2 == 0) {
                System.out.println(num);
            }
        }
    }
}

class Task2Demo {
    public static void main(String[] args) {
        Task2 task2 = new Task2();
        task2.printEvenNumbers();
    }
}