package no_more_manual_level_up_automation.practice_seven.collections.additional_tasks.user_actions_history;

import java.util.ArrayDeque;
import java.util.Deque;

public class ActionHistory {

    private Deque<String> undoStack = new ArrayDeque<>();
    private Deque<String> redoStack = new ArrayDeque<>();

    public void addAction(String action) {
        if (action == null) return;
        undoStack.push(action);
        redoStack.clear();
    }

    public void undoAction() {
        if (!undoStack.isEmpty()) {
            String undo = undoStack.pop();
            redoStack.push(undo);
        }
    }

    public void redoAction() {
        if (!redoStack.isEmpty()) {
            String redo = redoStack.pop();
            undoStack.push(redo);
        }
    }

    public void printStacks() {
        System.out.println("Done actions:");
        undoStack.forEach(System.out::println);
        System.out.println("Redo actions:");
        redoStack.forEach(System.out::println);
    }
}

class ActionHistoryDemo {
    public static void main(String[] args) {
        ActionHistory actionHistory = new ActionHistory();
        actionHistory.addAction("Action_1");
        actionHistory.addAction("Action_2");
        actionHistory.addAction("Action_3");
        actionHistory.addAction("Action_4");
        actionHistory.addAction("Action_5");
        actionHistory.printStacks();

        System.out.println("-------------");
        actionHistory.undoAction();
        actionHistory.undoAction();
        actionHistory.printStacks();

        System.out.println("-------------");
        actionHistory.redoAction();
        actionHistory.redoAction();
        actionHistory.printStacks();

        System.out.println("-------------");
        actionHistory.undoAction();
        actionHistory.undoAction();
        actionHistory.printStacks();

        System.out.println("-------------");
        actionHistory.addAction("Action_6");
        actionHistory.printStacks();

        System.out.println("-------------");
        actionHistory.redoAction();
        actionHistory.redoAction();
        actionHistory.printStacks();

        System.out.println("-------------");
        actionHistory.addAction(null);
        actionHistory.printStacks();
    }
}