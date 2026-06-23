package cleancode.boundary.wrapping;

/**
 * 우리 도메인이 정의한 날씨 조회 인터페이스 — 외부 경계.
 *
 * 우리 코드는 외부 SDK 가 아니라 이 인터페이스에만 의존한다.
 * SDK 가 바뀌어도 영향은 이 경계를 구현한 어댑터 한 곳에만 갇힌다.
 */
public interface WeatherClient {

    Weather getWeather(String city);
}
