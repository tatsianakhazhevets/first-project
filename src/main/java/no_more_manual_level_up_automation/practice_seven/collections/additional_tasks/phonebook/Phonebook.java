package no_more_manual_level_up_automation.practice_seven.collections.additional_tasks.phonebook;

import java.util.HashMap;
import java.util.Map;

public class Phonebook {

    private Map<String, String> phonebook = new HashMap<>();

    public void addPhoneNumber(String name, String phoneNumber) {
        phonebook.put(name, phoneNumber);
    }

    public String getPhoneNumberByName(String name) {
        if (!phonebook.containsKey(name)) {
            System.out.println("The number does not exist.");
            return null;
        }

        return phonebook.get(name);
    }
}

class PhonebookDemo {
    public static void main(String[] args) {
        Phonebook phonebook = new Phonebook();
        phonebook.addPhoneNumber("Petya", "123456");
        phonebook.addPhoneNumber("Kolya", "456987");
        phonebook.addPhoneNumber("Olya", "147852");
        phonebook.addPhoneNumber("Anna", "963258");
        phonebook.addPhoneNumber("Kirill", "753159");
        System.out.println(phonebook.getPhoneNumberByName("Anna"));
    }
}