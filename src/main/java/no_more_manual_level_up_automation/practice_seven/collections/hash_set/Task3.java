package no_more_manual_level_up_automation.practice_seven.collections.hash_set;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class Task3 {

    private final List<String> words
            = new LinkedList<>(List.of("apple", "orange", "banana", "apple", "orange", "banana"));

    private Set<String> moveListToSet() {
        return new HashSet<>(words);
    }

    public void printResult() {
        System.out.println("HashSet Task 3 -> Transform a List to a Set:");
        moveListToSet().forEach(System.out::println);
    }
}

class Task3Demo {
    public static void main(String[] args) {
        Task3 task3 = new Task3();
        task3.printResult();
    }
}