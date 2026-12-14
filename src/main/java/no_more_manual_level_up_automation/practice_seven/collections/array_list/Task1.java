package no_more_manual_level_up_automation.practice_seven.collections.array_list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Task1 {

    private final List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 5, 7, 20, 89));

    public void addNumber(int number) {
        numbers.add(number);
    }

    public void printNumbers() {
        System.out.println("ArrayList Task 1 -> Print all numbers in the list:");
        numbers.forEach(System.out::println);
    }
}

class Task1Demo {
    public static void main(String[] args) {
        Task1 task1 = new Task1();
        task1.addNumber(100);
        task1.printNumbers();
    }
}