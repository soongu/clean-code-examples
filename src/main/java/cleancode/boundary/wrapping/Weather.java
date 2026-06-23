package cleancode.boundary.wrapping;

/**
 * 우리 도메인의 날씨 — 온도(섭씨)와 습도(%).
 *
 * 외부 SDK 의 Map 과 줄임말 키 대신, 의미가 분명한 우리 타입을 쓴다.
 */
public record Weather(int temperature, int humidity) {
}
