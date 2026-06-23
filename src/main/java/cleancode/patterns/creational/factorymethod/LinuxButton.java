package cleancode.patterns.creational.factorymethod;

/**
 * [기초 과제] 새 OS 추가 — 팩토리에 한 줄만 더하면 호출부는 그대로다(OCP).
 */
public class LinuxButton implements Button {

    @Override
    public String draw() {
        return "[리눅스 버튼]";
    }
}
