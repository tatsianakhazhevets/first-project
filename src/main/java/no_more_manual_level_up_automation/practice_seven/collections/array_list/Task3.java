package no_more_manual_level_up_automation.practice_seven.collections.array_list;

import java.util.ArrayList;
import java.util.List;

public class Task3 {

    private final List<String> words
            = new ArrayList<>(List.of("level", "environment", "test", "", "pass"));

    private String getLongestWord() {
        String longest = "";

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }
        return longest;
    }

    public void printLongestWord() {
        System.out.println("ArrayList Task 3 -> Print the longest string:");
        System.out.println(getLongestWord());
    }
}

class Task3Demo {
    public static void main(String[] args) {
        Task3 task3 = new Task3();
        task3.printLongestWord();
    }
}