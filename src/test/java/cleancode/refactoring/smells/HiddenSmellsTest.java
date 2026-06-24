package cleancode.refactoring.smells;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import cleancode.refactoring.smells.FeatureEnvy.Address;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Step 2 — 덜 보이지만 치명적인 스멜 셋(기능 욕심·데이터 뭉치·산탄총 수술)도 동작은 멀쩡하다.
 * 이 냄새들은 '한 줄'이 아니라 '관계'에서 난다 — 그래서 눈이 더 필요하다.
 */
class HiddenSmellsTest {

    @DisplayName("기능 욕심: 남의 데이터만 꺼내 쓰는 format 도 주소는 제대로 만든다")
    @Test
    void featureEnvy() {
        FeatureEnvy sut = new FeatureEnvy();
        assertEquals("06000 서울 강남대로 1",
            sut.format(new Address("06000", "서울", "강남대로 1")));
    }

    @DisplayName("데이터 뭉치: 네 인자가 늘 함께 다녀도 거리·동일점 계산은 맞는다")
    @Test
    void dataClumps() {
        DataClumps sut = new DataClumps();
        assertEquals(5.0, sut.distance(0, 0, 3, 4));
        assertTrue(sut.isSamePoint(1, 1, 1, 1));
    }

    @DisplayName("산탄총 수술: 10% 정책이 세 메서드에 흩어져 있어도 계산은 일치한다")
    @Test
    void shotgunSurgery() {
        ShotgunSurgery sut = new ShotgunSurgery();
        assertEquals(100, sut.taxOf(1000));
        assertEquals(1100, sut.totalWithTax(1000));
        assertEquals("부가세 10% 포함", sut.taxLabel());
    }
}
