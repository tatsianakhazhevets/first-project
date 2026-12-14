package no_more_manual_level_up_automation.practice_seven.collections.linked_hash_map;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task3 {

    private static final int MAX_HISTORY_SIZE = 10;
    private Map<Integer, String> viewHistory = new LinkedHashMap<>();

    public void addSearchPage(int id, String page) {
        if (viewHistory.size() == MAX_HISTORY_SIZE && !viewHistory.containsKey(id)) {
            Integer firstKey = viewHistory.keySet().iterator().next();
            viewHistory.remove(firstKey);
        }
        viewHistory.put(id, page);
    }

    public void printViewHistory() {
        viewHistory.forEach((id, page) -> System.out.println(id + " - " + page));
    }
}

class Task3Demo {
    public static void main(String[] args) {
        Task3 task3 = new Task3();
        System.out.println("LinkedHashMap Task 3 -> Print pairs in the LinkedHashMap with max 10 pairs:");

        for (int i = 1; i <= 11; i++) {
            task3.addSearchPage(i, "Page" + i);
        }

        task3.printViewHistory();
    }
}