package cleancode.boundary.wrapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import cleancode.boundary.wrapping.acme.AcmeWeatherSdk;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class WeatherServiceTest {

    /** 테스트용 가짜 WeatherClient — SDK 없이 원하는 날씨를 돌려준다. */
    private static class StubWeatherClient implements WeatherClient {
        private final Weather fixed;

        StubWeatherClient(Weather fixed) {
            this.fixed = fixed;
        }

        @Override
        public Weather getWeather(String city) {
            return fixed;
        }
    }

    @DisplayName("어댑터가 SDK 의 Map 을 우리 Weather 로 정확히 변환한다")
    @Test
    void adapterConvertsSdkMapToWeather() {
        AcmeWeatherAdapter adapter = new AcmeWeatherAdapter(new AcmeWeatherSdk());

        Weather weather = adapter.getWeather("SEOUL");
        assertEquals(21, weather.temperature());
        assertEquals(55, weather.humidity());
    }

    @DisplayName("서비스는 가짜 WeatherClient 를 끼워도 SDK 없이 동작한다(결합 분리)")
    @Test
    void serviceWorksWithStubClient() {
        WeatherClient stub = new StubWeatherClient(new Weather(30, 70));
        WeatherService service = new WeatherService(stub);

        assertEquals("30도, 습도 70%", service.describe("ANY"));
    }

    @DisplayName("Before(직접 SDK)와 After(어댑터 경유)가 같은 요약 문구를 낸다")
    @Test
    void beforeAndAfterProduceSameDescription() {
        DirectWeatherService before = new DirectWeatherService();
        WeatherService after = new WeatherService(
                new AcmeWeatherAdapter(new AcmeWeatherSdk()));

        assertEquals(before.describe("SEOUL"), after.describe("SEOUL"));
    }
}
