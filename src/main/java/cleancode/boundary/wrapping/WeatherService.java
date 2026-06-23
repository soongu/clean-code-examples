package cleancode.boundary.wrapping;

/**
 * After — 우리 경계(WeatherClient)에만 의존하는 서비스.
 *
 * 외부 SDK 의 존재를 전혀 모른다. Map 도, 줄임말 키도 보이지 않는다.
 * 덕분에 테스트에서는 가짜 WeatherClient 를 끼워 SDK 없이 동작을 검증할 수 있다.
 */
public class WeatherService {

    private final WeatherClient client;

    public WeatherService(WeatherClient client) {
        this.client = client;
    }

    /** 도시의 "체감 요약" 문구를 만든다 — 깔끔한 Weather 타입만 다룬다. */
    public String describe(String city) {
        Weather weather = client.getWeather(city);
        return weather.temperature() + "도, 습도 " + weather.humidity() + "%";
    }
}
