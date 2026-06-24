package cleancode.refactoring.exercise;

/**
 * [기초] 출력 약속(이음새). 콘솔이든 테스트용 가짜든, "메시지를 출력한다"만 정한다.
 */
public interface Printer {

    void print(String message);
}
