package cleancode.functions.cqs;

import java.util.HashMap;
import java.util.Map;

public class CqsAfter {

    private final Map<String, String> store = new HashMap<>();

    public boolean exists(String key) {
        return store.containsKey(key);
    }

    public void set(String key, String value) {
        store.put(key, value);
    }

    public String get(String key) {
        return store.get(key);
    }
}
