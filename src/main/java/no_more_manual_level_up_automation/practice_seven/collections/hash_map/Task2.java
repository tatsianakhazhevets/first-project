package no_more_manual_level_up_automation.practice_seven.collections.hash_map;

import java.util.HashMap;
import java.util.Map;

public class Task2 {

    private final Map<String, Integer> map = new HashMap<>(Map.of("Kolya", 18, "Petya",
            17, "Olya", 19, "Katya", 16, "Sergei", 20));

    public void isContainName(String name) {
        if(map.containsKey(name)) {
            System.out.println("The age of " + name + " is " + map.get(name));
        } else {
            System.out.println("Name not found");
        }
    }
}

class Task2Demo {
    public static void main(String[] args) {
        Task2 task2 = new Task2();
        System.out.println("HashMap Task 2 -> Check if a key exists in the HashMap:");
        task2.isContainName("Kolya");
    }
}