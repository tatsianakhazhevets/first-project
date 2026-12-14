package no_more_manual_level_up_automation.practice_seven.collections.linked_list;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;

public class Task3 {

    private final Deque<String> strings
            = new LinkedList<>(List.of("list", "array", "set", "queue", "map"));

    public void printFirstAndLast() {
        System.out.println("LinkedList Task 3 -> Print first and last element in the List:");
        System.out.println("First element: " + strings.getFirst() +
                "\nLast element: " + strings.getLast());
    }
}

class Task3Demo {
    public static void main(String[] args) {
        Task3 task3 = new Task3();
        task3.printFirstAndLast();
    }
}