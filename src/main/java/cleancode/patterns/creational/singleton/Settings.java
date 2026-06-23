package cleancode.patterns.creational.singleton;

import java.util.HashMap;
import java.util.Map;

/**
 * 고전적인 싱글톤 — 인스턴스를 딱 하나만 만들어 모두가 같은 것을 쓰게 한다.
 *
 * 생성자를 private 으로 막아 외부에서 new 를 못 하게 하고, getInstance() 만 열어 둔다.
 * 처음 부를 때 만들어 보관(lazy), 그다음부터는 같은 것을 돌려준다.
 *
 * ⚠️ 이 lazy 방식은 여러 스레드가 동시에 처음 부르면 인스턴스가 둘 생길 틈이 있다.
 * 그래서 실무에서는 다음 시간에 볼 enum 싱글톤이 더 안전한 기본값으로 권장된다.
 */
public class Settings {

    private static Settings instance;

    private final Map<String, String> values = new HashMap<>();

    private Settings() {
    }

    public static Settings getInstance() {
        if (instance == null) {
            instance = new Settings();
        }
        return instance;
    }

    public void set(String key, String value) {
        values.put(key, value);
    }

    public String get(String key) {
        return values.get(key);
    }
}
