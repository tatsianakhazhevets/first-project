package no_more_manual_level_up_automation.practice_seven.collections.linked_hash_map;

import java.util.LinkedHashMap;
import java.util.Map;

public class Task2 {

    private Map<String, String> phoneBook = new LinkedHashMap<>();

    public void addContact(String name, String phone) {
        phoneBook.put(name, phone);
    }

    public void getContact(String contact) {
        System.out.println("LinkedHashMap Task 2 -> Check whether the key is contained in the LinkedHashMap and return its value:");
        if (phoneBook.containsKey(contact)) {
            System.out.println(phoneBook.get(contact));
        } else {
            System.out.println("Contact is not found");
        }
    }
}

class Task2Demo {
    public static void main(String[] args) {
        Task2 task2 = new Task2();
        task2.addContact("Contact1", "147-258-369");
        task2.addContact("Contact2", "123-456-789");
        task2.addContact("Contact3", "963-852-741");
        task2.addContact("Contact4", "753-951-852");
        task2.addContact("Contact5", "654-987-321");
        task2.getContact("Contact1");
    }
}