package cleancode.patterns.structural.adapter;

/**
 * 우리 코드가 기대하는 약속(타깃). 메시지를 "보낸다"는 한 가지만 안다.
 *
 * 우리 애플리케이션 전체는 이 인터페이스에만 의존한다. 그 뒤에 외부 SMS 가 있든,
 * 이메일이 있든, 가짜 구현이 있든 호출부는 모른다 — 그게 약속에 기대는 힘이다.
 */
public interface MessageSender {

    void send(String to, String text);
}
