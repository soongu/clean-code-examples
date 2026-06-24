package cleancode.refactoring.exercise;

/**
 * [과제 1 기초] After — 점수 계산과 등급 판정을 각각 작은 함수로 추출하고, 매직 넘버에 이름을 붙인다.
 * monthlyGrade 는 "점수 구하고 → 등급 정하고 → 문장 만든다"는 흐름만 읽힌다.
 */
public class MonthlyGrade {

    private static final int POST_WEIGHT = 10;
    private static final int COMMENT_WEIGHT = 3;
    private static final int GOLD_THRESHOLD = 500;
    private static final int SILVER_THRESHOLD = 200;

    public String monthlyGrade(int posts, int comments, int likes) {
        int score = scoreOf(posts, comments, likes);
        String grade = gradeOf(score);
        return "점수 " + score + "점, 등급 " + grade;
    }

    private int scoreOf(int posts, int comments, int likes) {
        int score = posts * POST_WEIGHT + comments * COMMENT_WEIGHT + likes;
        return Math.max(score, 0);
    }

    private String gradeOf(int score) {
        if (score >= GOLD_THRESHOLD) {
            return "GOLD";
        }
        if (score >= SILVER_THRESHOLD) {
            return "SILVER";
        }
        return "BRONZE";
    }
}
