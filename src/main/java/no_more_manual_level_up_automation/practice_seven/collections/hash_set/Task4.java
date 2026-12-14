package no_more_manual_level_up_automation.practice_seven.collections.hash_set;

import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Task4 {

    private final Set<String> names
            = new HashSet<>(List.of("Anna", "Tania", "Olga", "Petya", "Kolya"));

    private boolean isContained(String name) {
        return names.contains(name);
    }

    public void checkName(String name) {
        System.out.println(isContained(name) ? "Your name is present" : "Your name is not present");
    }
}

class Task4Demo{
    public static void main(String[] args) {
        Task4 task4 = new Task4();
        System.out.println("HashSet Task 4 -> Check if a name is contained in the HashSet");
        System.out.print("Input the name: ");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        task4.checkName(name);
    }
}