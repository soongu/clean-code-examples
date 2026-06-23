package cleancode.errors.nullreturn;

/**
 * 등급을 가진 회원. Before/After 가 공유하는 단순 도메인 객체.
 */
public record Member(Long id, String name, String grade) {
}
