package no_more_manual_level_up_automation.practice_seven.collections.array_deque;

import java.util.ArrayDeque;
import java.util.Queue;

public class Task1 {

    private Queue<Integer> numbers = new ArrayDeque<>();

    public void addNumber(int num) {
        numbers.offer(num);
    }

    public void processArrayDeque() {
        System.out.println("ArrayDeque Task1 -> Add and retrieve elements using FIFO in the ArrayDeque");
        while (!numbers.isEmpty()) {
            System.out.println(numbers.poll());
        }
    }
}

class Task1Demo {
    public static void main(String[] args) {
        Task1 task1 = new Task1();
        task1.addNumber(5);
        task1.addNumber(6);
        task1.addNumber(7);
        task1.addNumber(8);
        task1.addNumber(9);
        task1.processArrayDeque();
    }
}