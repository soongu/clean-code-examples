package cleancode.errors.nullreturn;

import java.util.Map;

/**
 * 등급에 맞는 할인 정책을 찾아 준다.
 *
 * 매칭되는 등급이 없을 때 null 을 돌려주지 않는다.
 * 대신 "아무것도 깎지 않는" NoDiscountPolicy 를 돌려줘,
 * 호출부가 정책을 그냥 적용하기만 하면 되도록 한다.
 */
public class DiscountPolicyFinder {

    private final Map<String, DiscountPolicy> policies = Map.of(
            "VIP", new BasicDiscountPolicy()
    );

    /** 등급에 맞는 정책을 찾는다. 없으면 NoDiscountPolicy(할인 0%)를 반환한다. */
    public DiscountPolicy findByGrade(String grade) {
        return policies.getOrDefault(grade, NoDiscountPolicy.NONE);
    }
}
