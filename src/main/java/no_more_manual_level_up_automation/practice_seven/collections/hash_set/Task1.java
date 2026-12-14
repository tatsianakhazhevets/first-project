package no_more_manual_level_up_automation.practice_seven.collections.hash_set;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Task1 {

    private final Set<Integer> numbers = new HashSet<>(List.of(1, 3, 5, 7, 9));

    public void printHashSet() {
        System.out.println("HashSet Task 1 -> Print all numbers in the HashSet:");
        numbers.forEach(System.out::println);
    }
}

class Task1Demo {
    public static void main(String[] args) {
        Task1 task1 = new Task1();
        task1.printHashSet();
    }
}