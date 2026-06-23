package cleancode.solid.dip;

/**
 * [응용 과제] After — 고수준 정책이 출력 약속(OutputTarget)에만 기댄다.
 *
 * 무엇으로 출력할지는 바깥에서 생성자로 끼워 준다(의존성 주입).
 * 콘솔에서 파일로 바꿔도 이 클래스는 그대로다.
 */
public class ReportServiceAfter {

    private final OutputTarget target;

    public ReportServiceAfter(OutputTarget target) {
        this.target = target;
    }

    public String report(String content) {
        return target.output(content);
    }
}
