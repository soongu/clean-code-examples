package cleancode.patterns.behavioral.templatemethod;

/**
 * 템플릿 메서드 — 절차의 뼈대는 부모가 고정하고, 달라지는 한 부분만 자식이 채운다.
 *
 * generate() 가 헤더 → 본문 → 푸터 순서를 못 박는다(이게 "템플릿"). 가운데 body() 만
 * 추상 메서드라, CSV·HTML 자식이 그 한 칸만 다르게 채운다. 순서를 바꿀 수 없게 generate 는
 * final 로 잠근다. 절차가 한 곳에 모여, 헤더·푸터 규칙이 바뀌어도 자식들은 손댈 필요가 없다.
 *
 * 전략 패턴과의 차이: 여기서는 달라지는 부분을 "자식 클래스의 상속"으로 채운다. 전략은 같은 일을
 * "객체를 주입(위임)"으로 채운다. 변하는 게 하나고 컴파일 시점에 고정이면 템플릿, 여럿이고
 * 런타임에 갈아 끼우고 싶으면 전략이 어울린다.
 */
public abstract class ReportGenerator {

    // 템플릿 메서드 — 절차의 뼈대를 고정한다(자식이 순서를 못 바꾸게 final)
    public final String generate() {
        return header() + body() + footer();
    }

    private String header() {
        return "[리포트 시작]\n";
    }

    // 자식이 채우는 한 칸 — 본문 형식만 다르다
    protected abstract String body();

    private String footer() {
        return "\n[리포트 끝]";
    }
}
