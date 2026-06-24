package cleancode.patterns.structural.proxy;

/**
 * 이미지의 약속. "화면에 표시한다"는 한 가지만 안다.
 *
 * 진짜 이미지든, 그 앞에 세운 대리인(프록시)이든 호출부는 이 인터페이스 하나로 본다.
 * 그래서 무거운 로딩을 언제 할지는 뒤에서 바꿔 끼워도 호출부는 모른다.
 */
public interface Image {

    String display();
}
