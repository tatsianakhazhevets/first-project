package no_more_manual_level_up_automation.practice_seven.collections.tree_set;

import java.util.Set;
import java.util.TreeSet;

public class Task2 {

    private Set<Integer> numbers = new TreeSet<>();

    public void addInteger(int num) {
        numbers.add(num);
    }

    public void printTreeSet() {
        System.out.println("TreeSet Task 2 -> Print all added numbers in the TreeSet:");
        numbers.forEach(System.out::println);
    }
}

class Task2Demo {
    public static void main(String[] args) {
        Task2 task2 = new Task2();
        task2.addInteger(4);
        task2.addInteger(4);
        task2.addInteger(7);
        task2.addInteger(-63);
        task2.addInteger(0);
        task2.printTreeSet();
    }
}