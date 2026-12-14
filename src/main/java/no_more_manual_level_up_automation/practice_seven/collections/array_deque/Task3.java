package no_more_manual_level_up_automation.practice_seven.collections.array_deque;

import java.util.ArrayDeque;

public class Task3 {

    private ArrayDeque<Integer> numbers = new ArrayDeque<>();

    public void addFirstNumber(int num) {
        numbers.addFirst(num);
    }

    public void addLastNumber(int num) {
        numbers.addLast(num);
    }

    public void processAndPrintArrayDequeAsQueue() {
        System.out.println("ArrayDeque Task3 -> add and print elements like in the Queue and using the ArrayDeque");

        while (!numbers.isEmpty()) {
            System.out.println(numbers.removeFirst());

            if (!numbers.isEmpty()) {
                System.out.println(numbers.removeLast());
            }
        }
    }
}

class Task3Demo {
    public static void main(String[] args) {
        Task3 task3 = new Task3();
        task3.addFirstNumber(1);
        task3.addLastNumber(2);
        task3.addFirstNumber(3);
        task3.addLastNumber(4);
        task3.addFirstNumber(5);
        task3.processAndPrintArrayDequeAsQueue();
    }
}