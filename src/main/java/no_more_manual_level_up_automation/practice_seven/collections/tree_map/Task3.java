package no_more_manual_level_up_automation.practice_seven.collections.tree_map;

import java.util.Map;
import java.util.TreeMap;

public class Task3 {

    private final TreeMap<Integer, String> employees = new TreeMap<>(Map.of(113, "Oleg", 321, "Olga",
            159, "Kirill", 654, "Tania", 789, "Katia"));

    public void findNearestHigherId(int id) {
        System.out.println("TreeMap Task 3 -> Print nearest higher key in the TreeMap:");
        Integer nextId = employees.higherKey(id);

        if (nextId != null) {
            System.out.println(nextId + " - " + employees.get(nextId));
        } else {
            System.out.println("No appropriate value");
        }
    }

    public void findNearestLowerId(int id) {
        System.out.println("TreeMap Task 3 -> Print nearest lower key in the TreeMap:");
        Integer nextId = employees.lowerKey(id);

        if (nextId != null) {
            System.out.println(nextId + " - " + employees.get(nextId));
        } else {
            System.out.println("No appropriate value");
        }
    }
}

class Task3Demo {
    public static void main(String[] args) {
        Task3 task3 = new Task3();
        task3.findNearestHigherId(555);
        task3.findNearestLowerId(210);
    }
}