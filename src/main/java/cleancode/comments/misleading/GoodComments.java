package cleancode.comments.misleading;

/**
 * 좋은 주석의 예 — 주석을 무조건 지우는 게 아니라,
 * 코드로 표현할 수 없는 의도·경고·배경만 남긴다.
 */
public class GoodComments {

    // 이벤트 시작 0시에 트래픽이 몰리므로, 이 시간대만 캐시 TTL을 짧게 둔다. (의도/배경)
    static final int EVENT_CACHE_TTL_SECONDS = 5;

    /**
     * 결제 금액을 원 단위로 반올림한다.
     *
     * @param amount 0 이상의 결제 금액
     * @return 반올림된 원 단위 금액
     */
    public long roundToWon(double amount) {
        return Math.round(amount);
    }

    public void deleteExpiredSessions() {
        // ⚠️ 이 순서를 뒤집으면 외래 키 제약으로 삭제가 실패한다. 순서를 바꾸지 말 것. (경고)
        // TODO: 배치 분리 후 이 메서드는 스케줄러로 옮긴다. (JIRA-1234)
    }
}
