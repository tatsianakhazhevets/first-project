package no_more_manual_level_up_automation.practice_seven.collections.tree_map;

import java.util.Map;
import java.util.TreeMap;

public class Task2 {

    private final TreeMap<String, Integer> students = new TreeMap<>(Map.of("Denis", 5, "Tania", 10,
            "Nina", 9, "Mikhael", 9, "Artiom", 6));

    public void findMinAndMaxKeys() {
        System.out.println("TreeMap Task 2 -> Print min and max keys in the TreeMap:");
        String minKey = students.firstKey();
        String maxKey = students.lastKey();

        System.out.println(minKey + " - " + maxKey);
    }
}

class Task2Demo {
    public static void main(String[] args) {
        Task2 task2 = new Task2();
        task2.findMinAndMaxKeys();
    }
}