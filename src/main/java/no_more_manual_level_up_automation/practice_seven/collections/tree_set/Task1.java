package no_more_manual_level_up_automation.practice_seven.collections.tree_set;

import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class Task1 {

    private final Set<Integer> numbers = new TreeSet<>(List.of(5, -44, 0, 896, -1));

    public void printTreeSet() {
        System.out.println("TreeSet Task 1 -> Print all numbers in the TreeSet:");
        numbers.forEach(System.out::println);
    }
}

class Task1Demo {
    public static void main(String[] args) {
        Task1 task1 = new Task1();
        task1.printTreeSet();
    }
}