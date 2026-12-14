package no_more_manual_level_up_automation.practice_seven.collections.hash_map;

import java.util.HashMap;
import java.util.Map;

public class Task1 {

    private Map<String, Integer> map = new HashMap<>();

    public void addNameAndAge(String name, int age) {
        map.put(name, age);
    }

    public void printHashMap() {
        System.out.println("HashMap Task 1 -> Print all pairs in the HashMap:");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}

class Task1Demo {
    public static void main(String[] args) {
        Task1 task1 = new Task1();
        task1.addNameAndAge("Kolya", 18);
        task1.addNameAndAge("Petya", 17);
        task1.addNameAndAge("Olya", 19);
        task1.addNameAndAge("Katya", 16);
        task1.addNameAndAge("Sergei", 20);
        task1.printHashMap();
    }
}