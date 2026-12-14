package no_more_manual_level_up_automation.practice_seven.collections.hash_set;

import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Task2 {

    private final Set<Integer> numbers
            = new HashSet<>(List.of(0, 1, 2, 3, 4, 5, 6, 7, 8, 9));

    public boolean isContained(int num) {
        return numbers.contains(num);
    }
}

class Task2Demo {
    public static void main(String[] args) {
        Task2 task2 = new Task2();
        System.out.println("HashSet Task 2 -> Check if number is contained in the HashSet");
        System.out.print("Input the number: ");
        Scanner scanner = new Scanner(System.in);
        int num = scanner.nextInt();
        System.out.println(task2.isContained(num));
    }
}