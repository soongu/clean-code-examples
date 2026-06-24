package cleancode.patterns.structural.adapter;

/**
 * 우리가 고칠 수 없는 외부 SMS 라이브러리(어댑티). 시그니처가 우리와 다르다.
 *
 * 우리는 send(받는이, 내용) 으로 부르고 싶은데, 이쪽은 dispatch(전화번호, 본문) 으로
 * 부르고 전송 결과 코드("OK")를 돌려준다. 우리가 이 코드를 직접 수정할 수는 없다.
 * 그래서 마지막에 어떤 인자로 불렸는지를 필드에 기록해, 변환이 제대로 되는지 확인할 수 있게 했다.
 */
public class ThirdPartySms {

    private String lastPhoneNumber;
    private String lastBody;

    public String dispatch(String phoneNumber, String body) {
        this.lastPhoneNumber = phoneNumber;
        this.lastBody = body;
        return "OK";
    }

    public String getLastPhoneNumber() {
        return lastPhoneNumber;
    }

    public String getLastBody() {
        return lastBody;
    }
}
