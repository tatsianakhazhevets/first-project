package no_more_manual_level_up_automation.practice_seven.collections.priority_queue;

import java.util.PriorityQueue;
import java.util.Queue;

public class Task1 {

    private Queue<Integer> numbers = new PriorityQueue<>();

    public void addNumber(int num) {
        numbers.offer(num);
    }

    public void printAndDeleteNumber() {
        System.out.println("PriorityQueue Task 1 -> Print elements in the PriorityQueue with poll()");

        while (!numbers.isEmpty()) {
            System.out.println(numbers.poll());
        }
    }
}

class Task1Demo {
    public static void main(String[] args) {
        Task1 task1 = new Task1();
        task1.addNumber(5);
        task1.addNumber(12);
        task1.addNumber(99);
        task1.addNumber(-5);
        task1.addNumber(0);
        task1.printAndDeleteNumber();
    }
}