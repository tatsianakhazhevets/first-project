package no_more_manual_level_up_automation.practice_seven.collections.linked_hash_set;

import java.util.LinkedHashSet;
import java.util.Set;

public class Task1 {

    private Set<String> words = new LinkedHashSet<>();

    public void addWord(String word) {
        words.add(word);
    }

    public void printLinkedHashSet() {
        System.out.println("LinkedHashSet Task 1 -> Print all elements in the LinkedHashSet:");
        words.forEach(System.out::println);
    }
}

class Task1Demo {
    public static void main(String[] args) {
        Task1 task1 = new Task1();
        task1.addWord("table");
        task1.addWord("door");
        task1.addWord("chair");
        task1.addWord("window");
        task1.addWord("sofa");
        task1.printLinkedHashSet();
    }
}