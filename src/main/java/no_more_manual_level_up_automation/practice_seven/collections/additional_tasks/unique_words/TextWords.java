package no_more_manual_level_up_automation.practice_seven.collections.additional_tasks.unique_words;

import java.util.HashSet;
import java.util.Set;

public class TextWords {

    private Set<String> words = new HashSet<>();

    public void cleanWords() {
        words.clear();
    }

    public void addWords(String strings) {

        if (strings == null || strings.trim().isEmpty()) return;
        String[] array = strings.trim().toLowerCase().split("\\s+");

        for (String str : array) {
            words.add(str);
        }
    }

    public int getWordsQuantity() {
        return words.size();
    }

    public void printWords() {
        words.forEach(System.out::println);
    }
}

class TextWordsDemo {
    public static void main(String[] args) {
        TextWords tws = new TextWords();
        tws.addWords("apple banana apple orange banana");
        System.out.println(tws.getWordsQuantity());
        tws.printWords();

        System.out.println();
        tws.cleanWords();
        tws.addWords("apple Apple APPLE");
        System.out.println(tws.getWordsQuantity());
        tws.printWords();

        System.out.println();
        tws.cleanWords();
        tws.addWords("apple");
        System.out.println(tws.getWordsQuantity());
        tws.printWords();

        System.out.println();
        tws.cleanWords();
        tws.addWords(" apple    banana    apple    orange ");
        System.out.println(tws.getWordsQuantity());
        tws.printWords();

        System.out.println();
        tws.cleanWords();
        tws.addWords("");
        System.out.println(tws.getWordsQuantity());
        tws.printWords();

        System.out.println();
        tws.cleanWords();
        tws.addWords("    ");
        System.out.println(tws.getWordsQuantity());
        tws.printWords();

        System.out.println();
        tws.cleanWords();
        tws.addWords(null);
        System.out.println(tws.getWordsQuantity());
        tws.printWords();
    }
}