package cleancode.errors.optional;

/**
 * 회원. id·이메일·이름을 가진 단순 도메인 객체.
 */
public record Member(Long id, String email, String name) {
}
