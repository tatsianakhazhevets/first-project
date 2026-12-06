package no_more_manual_level_up_automation.practice_seven.collections.hash_set;

import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Task4 {
    private Set<String> names
            = new HashSet<>(List.of("Anna", "Tania", "Olga", "Petya", "Kolya"));

    public String isContained(String name) {
        return names.contains(name) ? "Your name is present" : "Your name is not present";
    }
}

class Task4Demo{
    public static void main(String[] args) {
        Task4 task4 = new Task4();
        System.out.println("HashSet Task 4 -> Check if name is contained in HashSet");
        System.out.print("Input the name: ");
        Scanner scanner = new Scanner(System.in);
        String name = scanner.nextLine();
        System.out.println(task4.isContained(name));
    }
}