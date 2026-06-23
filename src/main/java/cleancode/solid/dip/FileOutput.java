package cleancode.solid.dip;

/**
 * [응용 과제] After — 출력 약속의 구현 ②: 파일.
 *
 * 이 구현으로 갈아 끼워도 ReportServiceAfter 는 한 줄도 안 바뀐다.
 */
public class FileOutput implements OutputTarget {

    @Override
    public String output(String content) {
        return "[파일] " + content;
    }
}
