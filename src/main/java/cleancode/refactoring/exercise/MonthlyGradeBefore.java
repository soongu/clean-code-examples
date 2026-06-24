package cleancode.refactoring.exercise;

/**
 * [과제 1 기초] Before — 점수 계산·등급 판정·문자열 조립이 한 메서드에 섞인 긴 함수.
 */
public class MonthlyGradeBefore {

    public String monthlyGrade(int posts, int comments, int likes) {
        int score = posts * 10 + comments * 3 + likes;
        if (score < 0) {
            score = 0;
        }
        String grade;
        if (score >= 500) {
            grade = "GOLD";
        } else if (score >= 200) {
            grade = "SILVER";
        } else {
            grade = "BRONZE";
        }
        return "점수 " + score + "점, 등급 " + grade;
    }
}
