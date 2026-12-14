package no_more_manual_level_up_automation.practice_seven.collections.tree_set;

import java.util.List;
import java.util.TreeSet;

public class Task3 {

    private final TreeSet<Integer> numbers
            = new TreeSet<>(List.of(5, -44, 0, 896, -1, -100, 45687, 45, 8));

    public void printMinMaxNumbers() {
        Integer lower = numbers.first();
        Integer higher = numbers.last();

        System.out.println("TreeSet Task 3 -> Print min and max values from number in the TreeSet:");
        System.out.println(lower + " <- min | max -> " + higher);
    }
}

class Task3Demo{
    public static void main(String[] args) {
        Task3 task3 = new Task3();
        task3.printMinMaxNumbers();
    }
}