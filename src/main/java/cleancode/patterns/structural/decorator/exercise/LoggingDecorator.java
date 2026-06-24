package cleancode.patterns.structural.decorator.exercise;

/**
 * 구체 데코레이터 — 감싼 알림 결과 앞에 "[로그]" 태그를 덧붙인다.
 *
 * 자기 일은 "로그 태그 한 가지만" 안다. 안쪽이 무엇이든 base 에게 묻고 그 결과 앞에
 * 자기 태그만 얹는다.
 */
public class LoggingDecorator extends NotifierDecorator {

    public LoggingDecorator(Notifier base) {
        super(base);
    }

    @Override
    public String notify(String msg) {
        return "[로그]" + base.notify(msg);
    }
}
