package cleancode.refactoring.exercise;

import java.time.LocalTime;

/**
 * [기초] Before — 테스트를 짤 수 없는 인사말 생성기.
 *
 * new ConsolePrinter() 로 출력을 직접 만들고, LocalTime.now() 로 실행 시각에 묶인다.
 * 두 이음새가 막혀 있어 "오전 11시에 어떤 인사가 나오나"를 단언할 수 없다.
 */
public class GreetingBefore {

    public String greet(String name) {
        ConsolePrinter printer = new ConsolePrinter();
        LocalTime now = LocalTime.now();
        String hour = now.getHour() < 12 ? "좋은 아침" : "안녕하세요";
        String message = hour + ", " + name + "님!";
        printer.print(message);
        return message;
    }
}
