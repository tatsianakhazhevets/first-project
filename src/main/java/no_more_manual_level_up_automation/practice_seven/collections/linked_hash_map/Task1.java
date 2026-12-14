package no_more_manual_level_up_automation.practice_seven.collections.linked_hash_map;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task1 {

    private Map<String, Integer> users = new LinkedHashMap<>();

    public void addUser(String name, int age) {
        users.put(name, age);
    }

    public void printUsers() {
        System.out.println("LinkedHashMap Task 1 -> Print all pairs in the LinkedHashMap:");
        for (Map.Entry<String, Integer> entry : users.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }
    }
}

class Task1Demo {
    public static void main(String[] args) {
        Task1 task1 = new Task1();
        task1.addUser("Anna", 25);
        task1.addUser("Oleg", 26);
        task1.addUser("Maria", 27);
        task1.addUser("Ilia", 24);
        task1.addUser("Olga", 23);
        task1.printUsers();
    }
}