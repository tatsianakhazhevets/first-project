package no_more_manual_level_up_automation.practice_seven.collections.additional_tasks.unique_ids;

import java.util.HashSet;
import java.util.Set;

public class IdentifierStorage {

    private Set<Integer> ids = new HashSet<>();

    public void addId(int id) {
        ids.add(id);
    }

    public boolean containsId(int id) {
        return ids.contains(id);
    }
}

class IdentifierStorageDemo {
    public static void main(String[] args) {
        IdentifierStorage storage = new IdentifierStorage();
        storage.addId(100);
        storage.addId(101);
        storage.addId(102);
        storage.addId(103);
        storage.addId(104);
        System.out.println(storage.containsId(102)); // for checking, that "true" returns
        System.out.println(storage.containsId(105)); // for checking, that "false" returns
    }
}