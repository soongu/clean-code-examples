package cleancode.patterns.structural.facade.exercise;

/**
 * 서브시스템 ① 중복 확인. 이미 가입된 이메일인지 답한다.
 *
 * 여기서는 학습용으로, "dup@" 로 시작하는 이메일만 중복으로 본다(그 외엔 가입 가능).
 */
public class DuplicateChecker {

    public boolean isDuplicate(String email) {
        return email.startsWith("dup@");
    }
}
