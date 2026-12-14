package no_more_manual_level_up_automation.practice_seven.collections.array_deque;

import java.util.ArrayDeque;

public class Task2 {

    private ArrayDeque<Integer> numbers = new ArrayDeque<>();

    public void addElement(int num) {
        numbers.push(num);
    }

    public void processAndPrintArrayDequeAsStack() {
        System.out.println("ArrayDeque Task2 -> add and print elements like in the Stack and using the ArrayDeque");
        while (!numbers.isEmpty()) {
            System.out.println(numbers.pop());
        }
    }
}

class Task2Demo {
    public static void main(String[] args) {
        Task2 task2 = new Task2();
        task2.addElement(1);
        task2.addElement(2);
        task2.addElement(3);
        task2.addElement(4);
        task2.addElement(5);
        task2.processAndPrintArrayDequeAsStack();
    }
}