package no_more_manual_level_up_automation.practice_seven.collections.hash_map;

import java.util.HashMap;
import java.util.Map;

public class Task3 {

    private final Map<String, Integer> map = new HashMap<>(Map.of("Kolya", 18, "Petya",
            17, "Olya", 19, "Katya", 16, "Sergei", 20));

    public void printUsersUnder18() {
        System.out.println("HashMap Task 3 -> Check if value is less then 18 in the HashMap:");
        map.forEach((name, age) -> {
            if (age < 18) {
                System.out.println(name + " - " + age);
            }
        });
    }
}

class Task3Demo {
    public static void main(String[] args) {
        Task3 task3 = new Task3();
        task3.printUsersUnder18();
    }
}