package cleancode.functions.cqs;

import java.util.HashMap;
import java.util.Map;

public class CqsBefore {

    private final Map<String, String> store = new HashMap<>();

    public boolean set(String key, String value) {
        boolean isNew = !store.containsKey(key);
        store.put(key, value);
        return isNew;
    }

    public String get(String key) {
        return store.get(key);
    }
}
