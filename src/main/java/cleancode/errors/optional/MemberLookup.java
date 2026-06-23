package cleancode.errors.optional;

import java.util.Optional;

/**
 * Optional 을 다루는 여러 방법을 보여 주는 사용 데모.
 *
 * 같은 "없을 수 있음" 도, 상황에 따라 처리 방법이 다르다.
 * 반드시 있어야 하면 orElseThrow, 기본값으로 때우면 orElse,
 * 값이 있을 때만 변환하면 map 을 쓴다.
 */
public class MemberLookup {

    private final MemberDirectory directory;

    public MemberLookup(MemberDirectory directory) {
        this.directory = directory;
    }

    /** 반드시 있어야 하는 경우 — 없으면 예외로 끝낸다. */
    public Member getOrThrow(String email) {
        return directory.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("회원이 없습니다. " + email));
    }

    /** 없어도 괜찮은 경우 — 기본 이름으로 대체한다. */
    public String nameOrGuest(String email) {
        return directory.findByEmail(email)
                .map(Member::name)
                .orElse("게스트");
    }

    /** 값이 있을 때만 변환한다 — 없으면 빈 Optional 그대로 흘려보낸다. */
    public Optional<String> emailUpperCase(String email) {
        return directory.findByEmail(email)
                .map(member -> member.email().toUpperCase());
    }
}
