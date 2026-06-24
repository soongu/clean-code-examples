package cleancode.patterns.structural.proxy;

import java.util.ArrayList;
import java.util.List;

/**
 * Before — 갤러리를 만들 때 모든 이미지를 즉시(eager) 진짜로 로딩한다.
 *
 * 화면에는 한 장만 보여 줄 텐데도, 목록에 담는 순간 전부 디스크에서 읽는다. 안 볼 이미지까지
 * 미리 다 로딩해 시작이 느려진다. 프록시는 "볼 때 로딩"으로 이 낭비를 없앤다.
 */
public class GalleryBefore {

    private final List<Image> images = new ArrayList<>();

    public GalleryBefore(List<String> filenames) {
        for (String filename : filenames) {
            images.add(new RealImage(filename));
        }
    }

    public String show(int index) {
        return images.get(index).display();
    }
}
