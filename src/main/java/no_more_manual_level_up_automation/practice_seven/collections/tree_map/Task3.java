package no_more_manual_level_up_automation.practice_seven.collections.tree_map;

import java.util.Map;
import java.util.TreeMap;

public class Task3 {
    private TreeMap<Integer, String> employees = new TreeMap<>(Map.of(113, "Oleg", 321, "Olga",
            159, "Kirill", 654, "Tania", 789, "Katia"));

    public void findNearestId(int id) {
        System.out.println("TreeMap Task 3 -> Print nearest key in TreeMap:");
        Integer nextId = employees.higherKey(id);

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
        task3.findNearestId(555);
    }
}