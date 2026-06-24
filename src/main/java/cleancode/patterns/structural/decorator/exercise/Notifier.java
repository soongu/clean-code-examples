package cleancode.patterns.structural.decorator.exercise;

/**
 * 알림의 약속(컴포넌트). 메시지를 받아 알림 문자열을 만든다는 한 가지만 안다.
 *
 * 기본 알림이든, 로그·시각 태그를 덧붙인 알림이든 모두 이 인터페이스 하나로 본다.
 * 그래서 데코레이터를 얼마든지 겹쳐 쌓을 수 있다.
 */
public interface Notifier {

    String notify(String msg);
}
