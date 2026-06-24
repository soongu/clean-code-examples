package cleancode.patterns.structural.proxy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ProxyTest {

    @BeforeEach
    void resetCounter() {
        RealImage.resetLoadCount();
    }

    @DisplayName("After: 프록시를 만들기만 하면 아직 진짜 로딩이 일어나지 않는다 (지연 로딩)")
    @Test
    void creatingProxyDoesNotLoad() {
        Image image = new ProxyImage("cat.png");

        assertEquals(0, RealImage.getLoadCount());
    }

    @DisplayName("After: display() 를 처음 부를 때 한 번 로딩되고, 다시 불러도 추가 로딩이 없다")
    @Test
    void proxyLoadsOnceOnFirstDisplay() {
        Image image = new ProxyImage("cat.png");

        assertEquals("표시: cat.png", image.display());
        assertEquals(1, RealImage.getLoadCount());

        assertEquals("표시: cat.png", image.display());
        assertEquals(1, RealImage.getLoadCount());
    }

    @DisplayName("Before: 즉시 로딩은 안 볼 이미지까지 목록에 담는 순간 전부 로딩한다")
    @Test
    void eagerLoadingLoadsEverythingUpFront() {
        GalleryBefore gallery = new GalleryBefore(List.of("a.png", "b.png", "c.png"));

        assertEquals(3, RealImage.getLoadCount());
        assertEquals("표시: a.png", gallery.show(0));
    }
}
