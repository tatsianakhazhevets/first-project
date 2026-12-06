package no_more_manual_level_up_automation.practice_seven.collections.additional_tasks.keys_values_storage;

import java.util.HashMap;
import java.util.Map;

public class AppConfigs {

    private Map<String, String> configs = new HashMap<>();

    public void addConfig(String name, String value) {
        configs.put(name, value);
    }

    public String getConfig(String name) {
        return configs.get(name);
    }

    public boolean checkConfig(String value) {
        return configs.containsValue(value);
    }

    public void printAllConfigs() {
        for (Map.Entry<String, String> entry : configs.entrySet()) {
            System.out.println(entry.getKey() + ":" + entry.getValue());
        }
    }
}

class AppConfigsDemo {
    public static void main(String[] args) {
        AppConfigs appConfigs = new AppConfigs();
        appConfigs.addConfig("BaseUrl", "http://localhost:8080");
        appConfigs.addConfig("User", "admin");
        appConfigs.addConfig("Password", "admin");
        System.out.println(appConfigs.getConfig("BaseUrl"));
        System.out.println(appConfigs.checkConfig("admin"));
        appConfigs.printAllConfigs();
    }
}