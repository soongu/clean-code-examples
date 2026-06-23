package cleancode.boundary.wrapping;

import cleancode.boundary.wrapping.acme.AcmeWeatherSdk;
import java.util.Map;

/**
 * Before — 외부 SDK 를 직접 쓰고, Map 파싱을 코드 곳곳에서 하는 서비스.
 *
 * 어색한 SDK 의 raw Map 과 "temp", "hum" 같은 키 문자열이
 * 우리 코드 한복판까지 그대로 들어와 있다.
 * SDK 가 키 이름이나 타입을 바꾸면, 이 Map 을 파싱하는 모든 곳이 깨진다.
 */
public class DirectWeatherService {

    private final AcmeWeatherSdk sdk = new AcmeWeatherSdk();

    /** 도시의 "체감 요약" 문구를 만든다 — Map 파싱이 이 서비스 안에 노출돼 있다. */
    public String describe(String cityCode) {
        Map<String, Object> raw = sdk.fetch(cityCode);
        int temp = (int) raw.get("temp");
        int hum = (int) raw.get("hum");
        return temp + "도, 습도 " + hum + "%";
    }
}
