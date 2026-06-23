package cleancode.patterns.creational.singleton;

import java.util.HashMap;
import java.util.Map;

/**
 * enum 싱글톤 — 자바에서 싱글톤을 만드는 가장 간단하고 안전한 방법.
 *
 * 원소가 INSTANCE 하나뿐인 enum 은 JVM 이 인스턴스를 정확히 하나만, 스레드 안전하게,
 * 직렬화·리플렉션 공격에도 견디게 보장한다. getInstance() 의 null 검사도 필요 없다.
 * 호출은 EnumSettings.INSTANCE 로 한다.
 */
public enum EnumSettings {

    INSTANCE;

    private final Map<String, String> values = new HashMap<>();

    public void set(String key, String value) {
        values.put(key, value);
    }

    public String get(String key) {
        return values.get(key);
    }
}
