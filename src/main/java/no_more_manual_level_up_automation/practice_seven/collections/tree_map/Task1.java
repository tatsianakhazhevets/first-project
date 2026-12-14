package no_more_manual_level_up_automation.practice_seven.collections.tree_map;

import java.util.Map;
import java.util.TreeMap;

public class Task1 {

    private Map<String, Integer> students = new TreeMap<>();

    public void addStudentWithGrade(String name, int grade) {
        students.put(name, grade);
    }

    public void printStudents() {
        System.out.println("TreeMap Task 1 -> Print sorted data in the TreeMap:");
        students.forEach((name, grade) ->
                System.out.println(name + " - " + grade));
    }
}

class Task1Demo {
    public static void main(String[] args) {
        Task1 task1 = new Task1();
        task1.addStudentWithGrade("Denis", 5);
        task1.addStudentWithGrade("Tania", 10);
        task1.addStudentWithGrade("Nina", 9);
        task1.addStudentWithGrade("Mikhael", 9);
        task1.addStudentWithGrade("Artiom", 6);
        task1.printStudents();
    }
}