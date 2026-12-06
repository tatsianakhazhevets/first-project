package no_more_manual_level_up_automation.practice_seven.collections.tree_set;

import java.util.List;
import java.util.TreeSet;

public class Task3 {
    private TreeSet<Integer> numbers
            = new TreeSet<>(List.of(5, -44, 0, 896, -1, -100, 45687, 45, 8));

    public void printLowerHigherNumbers(int num) {
        Integer lower = numbers.lower(num);
        Integer higher = numbers.higher(num);

        System.out.println("TreeSet Task 3 -> Print lower and higher values from number in the TreeSet:");
        System.out.println(lower + " <- " + num + " -> " + higher);
    }
}

class Task3Demo{
    public static void main(String[] args) {
        Task3 task3 = new Task3();
        task3.printLowerHigherNumbers(50);
    }
}