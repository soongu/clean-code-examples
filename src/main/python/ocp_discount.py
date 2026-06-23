"""OCP 대조 — 정적 타입 인터페이스 없이, 일급 함수로 확장점을 연다.

Java 에서는 DiscountPolicy 인터페이스 + 구현 클래스로 확장점을 만들었다.
Python 은 함수가 일급(first-class)이라, 등급 → 함수를 담은 dict 하나로 같은 일을 한다.
새 등급은 if-else 를 고치는 게 아니라 dict 에 한 줄을 "추가"한다 — 이것도 OCP.
"""

# 확장점: 등급마다 "가격을 어떻게 깎느냐"를 함수로 담는다.
DISCOUNT_POLICIES = {
    "GOLD": lambda price: price - price * 20 // 100,
    "SILVER": lambda price: price - price * 10 // 100,
    "BRONZE": lambda price: price - price * 5 // 100,
}


def discounted_price(grade, price):
    # 등급이 없으면 정가 그대로(할인 없음).
    policy = DISCOUNT_POLICIES.get(grade, lambda price: price)
    return policy(price)


if __name__ == "__main__":
    assert discounted_price("GOLD", 10_000) == 8_000
    assert discounted_price("SILVER", 10_000) == 9_000
    assert discounted_price("BRONZE", 10_000) == 9_500
    assert discounted_price("NONE", 10_000) == 10_000

    # 새 등급 추가 = dict 에 한 줄. 기존 함수는 건드리지 않는다.
    DISCOUNT_POLICIES["PLATINUM"] = lambda price: price - price * 30 // 100
    assert discounted_price("PLATINUM", 10_000) == 7_000

    print("ocp_discount: 모든 단언 통과")
