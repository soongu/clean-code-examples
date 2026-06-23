package cleancode.objects.demeter;

/**
 * 주소 — 도시와 거리를 담는 자료구조.
 * record 는 자료구조이므로 체인 접근이 디미터 예외에 해당한다.
 */
public record Address(String city, String street) {
}
