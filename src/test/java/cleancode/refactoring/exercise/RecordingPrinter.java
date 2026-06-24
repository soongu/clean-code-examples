package cleancode.refactoring.exercise;

import java.util.ArrayList;
import java.util.List;

/**
 * [기초] 테스트용 가짜 Printer. 진짜로 찍는 대신 출력된 메시지를 기록만 한다.
 */
class RecordingPrinter implements Printer {

    private final List<String> printed = new ArrayList<>();

    @Override
    public void print(String message) {
        printed.add(message);
    }

    int count() {
        return printed.size();
    }

    String last() {
        return printed.get(printed.size() - 1);
    }
}
