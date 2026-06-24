"""다형성으로 조건문 교체 — Python 대조.

자바에서는 등급 enum 에 행동을 실어 switch 를 없앴다. Python 에서는 '등급 -> 함수' 딕셔너리로 같은 분기 제거를 한다.
정적 타입이 없으니 인터페이스를 따로 선언할 필요도 없다 — 같은 방식으로 호출되는 무언가만 있으면 된다(덕 타이핑).
중요한 건 'switch/if 분기를 자료(객체·딕셔너리)로 바꾼다'는 리팩토링의 방향이지, 그 도구가 클래스냐 딕셔너리냐가 아니다.
"""


# Before — 등급 문자열로 분기하는 type code
def discount_before(grade, amount):
    if grade == "REGULAR":
        return 0
    elif grade == "VIP":
        return amount * 10 // 100
    elif grade == "VVIP":
        return amount * 20 // 100
    raise ValueError(f"알 수 없는 등급: {grade}")


# After — 등급 -> 할인 함수 딕셔너리. 새 등급은 항목 하나만 추가하면 된다.
DISCOUNTS = {
    "REGULAR": lambda amount: 0,
    "VIP": lambda amount: amount * 10 // 100,
    "VVIP": lambda amount: amount * 20 // 100,
}


def discount(grade, amount):
    if grade not in DISCOUNTS:
        raise ValueError(f"알 수 없는 등급: {grade}")
    return DISCOUNTS[grade](amount)


if __name__ == "__main__":
    for g in ("REGULAR", "VIP", "VVIP"):
        assert discount_before(g, 10000) == discount(g, 10000)
    print("OK:", {g: discount(g, 10000) for g in ("REGULAR", "VIP", "VVIP")})
