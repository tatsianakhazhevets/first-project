package no_more_manual_level_up_automation.practice_seven.collections.linked_list;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class Task5 {

    private final List<Integer> numbers
            = new LinkedList<>(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9));

    public void printListForwardAndBackward() {
        System.out.println("LinkedList Task 5 -> Print list using the ListIterator:");

        ListIterator<Integer> iterator = numbers.listIterator();

        System.out.println("Go forward: ");
        while (iterator.hasNext()) {
            System.out.print(iterator.next() + " ");
        }

        System.out.println("\nGo backward: ");
        while (iterator.hasPrevious()) {
            System.out.print(iterator.previous() + " ");
        }
    }
}

class Task5Demo {
    public static void main(String[] args) {
        Task5 task5 = new Task5();
        task5.printListForwardAndBackward();
    }
}