package cleancode.refactoring.legacy;

/**
 * 진짜 이메일을 보내는 구현(실제로는 SMTP 서버를 호출한다고 보면 된다).
 *
 * Before 코드는 이 클래스를 메서드 안에서 직접 new 로 만들어 버린다. 그래서 테스트만 돌려도
 * 실제 메일이 나가고, 바깥에서 가짜로 바꿔 끼울 틈이 없다 — 이음새가 막혀 있다.
 */
public class EmailSender implements Notifier {

    @Override
    public void send(String message) {
        // 실제 운영에서는 여기서 SMTP 서버로 메일을 발송한다.
    }
}
