package no_more_manual_level_up_automation.practice_seven.collections.linked_list;

import java.util.LinkedList;
import java.util.List;

public class Task1 {

    private final List<String> words
            = new LinkedList<>(List.of("list", "array", "set", "queue", "map"));

    public void printList() {
        System.out.println("LinkedList Task 1 -> Print all strings in the List:");
        words.forEach(System.out::println);
    }
}

class Task1Demo {
    public static void main(String[] args) {
        Task1 task1 = new Task1();
        task1.printList();
    }
}