package cleancode.solid.coupling;

/**
 * 알림 발송이라는 "약속"만 정의한 인터페이스.
 *
 * 주문 서비스는 이 약속에만 기대고, 누가 어떻게 보내는지는 모른다.
 * 덕분에 보내는 수단(이메일·SMS…)이 바뀌어도 서비스는 그대로다 — 약결합.
 */
public interface Notifier {

    String send(String item);
}
