"""전략 패턴 대조 — 자바는 전략마다 클래스를 만들지만, 파이썬은 함수가 일급이라 함수 하나가 곧 전략이다.

자바에서는 ShippingFeePolicy 인터페이스 + Standard/Express/Overnight 클래스로 전략을 나눴다.
파이썬은 "배송 방법 → 함수"를 담은 dict 하나면 끝난다. 새 배송 방법은 dict 에 함수 한 줄을 더한다.
"전략 패턴은 사실 함수 하나면 되는 자리가 많다"는 현대적 시각을 코드로 보여 주는 대조다.
(자바도 8 이후로는 람다로 같은 일을 한다 — ShippingFeeRegistry 의 Map<String, ShippingFeePolicy> 가 그 모습이다.)
"""

SHIPPING_POLICIES = {
    "STANDARD": lambda weight_gram: 3000,
    "EXPRESS": lambda weight_gram: 5000,
    "OVERNIGHT": lambda weight_gram: 9000 + (weight_gram // 1000) * 1000,
}


def shipping_fee(method, weight_gram):
    # 방법에 맞는 함수를 꺼내 그대로 부른다 — if 분기가 없다.
    policy = SHIPPING_POLICIES.get(method)
    if policy is None:
        raise ValueError(f"알 수 없는 배송 방법: {method}")
    return policy(weight_gram)


if __name__ == "__main__":
    assert shipping_fee("STANDARD", 1000) == 3000
    assert shipping_fee("EXPRESS", 1000) == 5000
    assert shipping_fee("OVERNIGHT", 1500) == 10000

    # 새 배송 방법 = dict 에 함수 한 줄. 기존 코드는 건드리지 않는다(OCP).
    SHIPPING_POLICIES["DRONE"] = lambda weight_gram: 15000
    assert shipping_fee("DRONE", 1000) == 15000

    print("strategy_as_function: 모든 단언 통과")
