package cleancode.boundary.wrapping;

import cleancode.boundary.wrapping.acme.AcmeWeatherSdk;
import java.util.Map;

/**
 * After — 외부 SDK 를 우리 경계(WeatherClient)로 감싸는 어댑터.
 *
 * SDK 의 어색한 Map 과 줄임말 키를 다루는 코드가 오직 이 한 클래스 안에만 있다.
 * SDK 가 키 이름이나 타입을 바꿔도, 고칠 곳은 이 어댑터 하나뿐이다.
 */
public class AcmeWeatherAdapter implements WeatherClient {

    private final AcmeWeatherSdk sdk;

    public AcmeWeatherAdapter(AcmeWeatherSdk sdk) {
        this.sdk = sdk;
    }

    @Override
    public Weather getWeather(String city) {
        Map<String, Object> raw = sdk.fetch(city);
        int temperature = (int) raw.get("temp");
        int humidity = (int) raw.get("hum");
        return new Weather(temperature, humidity);
    }
}
