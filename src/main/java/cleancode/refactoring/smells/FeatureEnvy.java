package cleancode.refactoring.smells;

/**
 * 코드 스멜 — 기능 욕심(Feature Envy).
 *
 * format 은 자기 클래스의 필드는 하나도 안 쓰고, Address 의 데이터(우편번호·도시·거리)만 줄줄이 꺼내 쓴다.
 * 이 메서드는 사실 Address 가 할 일을 부러워하고 있다 — 그 일은 Address 안으로 옮겨야 한다.
 * "데이터를 꺼내 와서 처리하지 말고, 데이터를 가진 쪽에 시켜라"(A-3 Tell, Don't Ask)가 돌아오는 자리다.
 */
public class FeatureEnvy {

    public record Address(String zipcode, String city, String street) {
    }

    public String format(Address address) {
        return address.zipcode() + " " + address.city() + " " + address.street();
    }
}
