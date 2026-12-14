package no_more_manual_level_up_automation.practice_seven.collections.additional_tasks.task_queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class TaskManagement {

    private Queue<String> tasks = new ArrayDeque<>();

    public void addTask(String task) {
        if (task == null) return;
        tasks.offer(task);
    }

    public void processAndPrintTask() {
        while (!tasks.isEmpty()) {
            System.out.println(tasks.poll());
        }
    }
}

class TaskManagementDemo {
    public static void main(String[] args) {
        TaskManagement taskManagement = new TaskManagement();
        taskManagement.addTask("Listening the lecture");
        taskManagement.addTask("Do the homework");
        taskManagement.addTask("Send the test result");
        taskManagement.addTask(null);
        taskManagement.processAndPrintTask();
    }
}