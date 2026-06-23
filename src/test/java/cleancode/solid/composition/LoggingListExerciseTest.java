package cleancode.solid.composition;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class LoggingListExerciseTest {

    @DisplayName("심화 과제 Before — ArrayList.addAll 은 add 를 안 불러 일괄 추가가 로그에서 빠진다")
    @Test
    void inheritanceMissesBulkLogs() {
        LoggingList<String> list = new LoggingList<>();

        list.add("a");
        list.addAll(List.of("b", "c"));

        assertEquals(1, list.getLogs().size());
        assertEquals(3, list.size());
    }

    @DisplayName("심화 과제 After — 컴포지션은 addAll 도 우리가 제어해 로그가 정확히 3건이다")
    @Test
    void compositionLogsEveryAddition() {
        LoggingListComposed<String> list = new LoggingListComposed<>(new ArrayList<>());

        list.add("a");
        list.addAll(List.of("b", "c"));

        assertEquals(3, list.getLogs().size());
        assertEquals(3, list.size());
    }
}
