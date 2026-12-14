package no_more_manual_level_up_automation.practice_seven.collections.linked_list;

import java.util.LinkedList;
import java.util.Queue;

public class Task2 {

    private Queue<String> tasks = new LinkedList<>();

    public void addTask(String task) {
        tasks.offer(task);
    }

    public void processTasks() {
        System.out.println("LinkedList Task 2 -> Print all tasks using FIFO:");
        while (!tasks.isEmpty()) {
            String task = tasks.poll();
            System.out.println(task);
        }
    }
}

class Task2Demo {
    public static void main(String[] args) {
        Task2 task2 = new Task2();
        task2.addTask("Read task");
        task2.addTask("Do task");
        task2.addTask("Complete task");
        task2.processTasks();
    }
}