package no_more_manual_level_up_automation.practice_seven.collections.additional_tasks.phonebook;

import java.util.HashMap;
import java.util.Map;

public class Phonebook {
    private Map<String, Integer> phonebook = new HashMap<>();

    public void addPhoneNumber(String name, int phoneNumber) {
        phonebook.put(name, phoneNumber);
    }

    public Integer getPhoneNumberByName(String name) {
        if (!phonebook.containsKey(name)) {
            System.out.println("The number is not exist.");
        }

        return phonebook.get(name);
    }
}

class PhonebookDemo {
    public static void main(String[] args) {
        Phonebook phonebook = new Phonebook();
        phonebook.addPhoneNumber("Petya", 123456);
        phonebook.addPhoneNumber("Kolya", 456987);
        phonebook.addPhoneNumber("Olya", 147852);
        phonebook.addPhoneNumber("Anna", 963258);
        phonebook.addPhoneNumber("Kirill", 753159);
        System.out.println(phonebook.getPhoneNumberByName("Anna"));
    }
}
