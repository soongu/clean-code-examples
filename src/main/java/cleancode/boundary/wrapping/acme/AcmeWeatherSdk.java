package cleancode.boundary.wrapping.acme;

import java.util.HashMap;
import java.util.Map;

/**
 * 우리가 고칠 수 없는 외부 날씨 SDK 흉내.
 *
 * API 가 어색하다 — 결과를 타입 없는 Map 으로 돌려주고,
 * 키 이름도 "temp", "hum" 처럼 줄임말이다.
 * 이 SDK 가 다음 버전에서 키 이름이나 반환 타입을 바꾸면,
 * 이 Map 을 직접 파싱하던 코드는 곳곳에서 깨진다.
 */
public class AcmeWeatherSdk {

    /** 도시 코드로 날씨를 조회한다. 키 "temp"(섭씨), "hum"(습도 %) 가 담긴 Map 을 돌려준다. */
    public Map<String, Object> fetch(String cityCode) {
        Map<String, Object> result = new HashMap<>();
        if ("SEOUL".equals(cityCode)) {
            result.put("temp", 21);
            result.put("hum", 55);
        } else {
            result.put("temp", 18);
            result.put("hum", 40);
        }
        return result;
    }
}
