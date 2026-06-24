package cleancode.refactoring.smells;

/**
 * 코드 스멜 — 산탄총 수술(Shotgun Surgery).
 *
 * '부가세율 10%'라는 한 가지 정책이 여러 메서드에 흩뿌려져 있다. 세율을 한 번 바꾸려면 여기저기 흩어진
 * 0.1 / "10%" 를 전부 찾아 고쳐야 한다 — 한 번의 변경이 산탄총처럼 여러 곳을 동시에 쏘아 맞춘다.
 * 큰 클래스가 '한 곳에 너무 많이 모인' 냄새라면, 산탄총 수술은 반대로 '한 가지가 너무 흩어진' 냄새다.
 */
public class ShotgunSurgery {

    public long taxOf(long price) {
        return Math.round(price * 0.1);
    }

    public long totalWithTax(long price) {
        return price + Math.round(price * 0.1);
    }

    public String taxLabel() {
        return "부가세 10% 포함";
    }
}
