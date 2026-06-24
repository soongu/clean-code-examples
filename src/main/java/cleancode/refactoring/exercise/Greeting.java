package cleancode.refactoring.exercise;

import java.time.LocalTime;

/**
 * [기초] After — 이음새 두 개를 연 모습.
 *
 * Printer 를 주입받고(객체 이음새), 시각을 파라미터로 받는다(값 이음새). 인사말 형식은 그대로다.
 * 이제 가짜 Printer 를 끼우고 고정된 시각을 넘겨 결과를 단언할 수 있다.
 */
public class Greeting {

    private final Printer printer;

    public Greeting(Printer printer) {
        this.printer = printer;
    }

    public String greet(String name, LocalTime now) {
        String hour = now.getHour() < 12 ? "좋은 아침" : "안녕하세요";
        String message = hour + ", " + name + "님!";
        printer.print(message);
        return message;
    }
}
