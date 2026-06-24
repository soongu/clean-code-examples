package cleancode.patterns.structural.decorator.exercise;

/**
 * 추상 데코레이터 — 알림을 "필드로 감싸고(has-a)" 기본 동작을 그대로 안쪽에 넘긴다.
 *
 * 자신도 Notifier 이면서, 또 다른 Notifier 하나를 품는다. 그래서 데코레이터가 데코레이터를
 * 감쌀 수 있다(겹겹이 쌓기). 구체 데코레이터는 이 위임 결과에 자기 태그만 덧붙이면 된다.
 */
public abstract class NotifierDecorator implements Notifier {

    protected final Notifier base;

    protected NotifierDecorator(Notifier base) {
        this.base = base;
    }

    @Override
    public String notify(String msg) {
        return base.notify(msg);
    }
}
