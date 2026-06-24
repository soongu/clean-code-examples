package cleancode.refactoring.exercise;

/**
 * [기초] 운영용 출력 — 실제로 콘솔에 찍는다.
 */
public class ConsolePrinter implements Printer {

    @Override
    public void print(String message) {
        System.out.println(message);
    }
}
