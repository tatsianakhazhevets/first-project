package no_more_manual_level_up_automation.practice_seven.collections.linked_hash_set;

import java.util.LinkedHashSet;
import java.util.Set;

public class Task2 {

    private Set<Integer> numbers = new LinkedHashSet<>();

    public void addNumber(int num) {
        numbers.add(num);
    }

    public void printLinkedHashSet() {
        System.out.println("LinkedHashSet Task 2 -> Implement method add() for the LinkedHashSet:");
        numbers.forEach(System.out::println);
    }
}

class Task2Demo {
    public static void main(String[] args) {
        Task2 task2 = new Task2();
        task2.addNumber(5);
        task2.addNumber(5);
        task2.addNumber(3);
        task2.addNumber(3);
        task2.addNumber(8);
        task2.addNumber(8);
        task2.addNumber(8);
        task2.addNumber(9);
        task2.addNumber(1);
        task2.addNumber(1);
        task2.printLinkedHashSet();
    }
}