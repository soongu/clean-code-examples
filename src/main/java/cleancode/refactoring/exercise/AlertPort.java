package cleancode.refactoring.exercise;

/**
 * [응용] 포트 — 코어가 바깥에 요구하는 '알림' 약속.
 *
 * 코어는 알림이 푸시인지 이메일인지 모른다. 이 포트에만 의존해, 어댑터를 가짜·진짜로 갈아 끼운다.
 */
public interface AlertPort {

    void alert(String message);
}
