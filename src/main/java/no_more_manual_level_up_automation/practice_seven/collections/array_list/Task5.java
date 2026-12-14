package no_more_manual_level_up_automation.practice_seven.collections.array_list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Task5 {

    private final List<Integer> numbers = new ArrayList<>(List.of(-4, 88, 1000, -78, 0));

    private int getMaxNumber() {
        return Collections.max(numbers);
    }

    public void printMaxNumber() {
        System.out.println("ArrayList Task 5 -> Print max number:");
        System.out.println(getMaxNumber());
    }
}

class Task5Demo {
    public static void main(String[] args) {
        Task5 task5 = new Task5();
        task5.printMaxNumber();
    }
}