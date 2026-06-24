"""구조 패턴 대조 — 파이썬에는 "데코레이터"가 언어 문법(@)으로 들어와 있다.

Java 에서는 같은 인터페이스를 구현한 데코레이터 클래스로 객체를 겹겹이 감쌌다.
파이썬은 함수를 감싸는 @데코레이터 문법이 표준이라, 값을 더하는 일을 함수 한 겹으로 표현한다.
"패러다임이 바뀌면 같은 의도라도 모습이 달라진다"를 보여 주는 대조다.
(주의: 파이썬 @데코레이터는 GoF 데코레이터의 "객체를 감싸 책임을 더한다"와 의도가 같되,
 함수 수준에서 동작한다 — 둘을 같은 것으로 외우지 말고 결을 비교해 두자.)
"""


def with_milk(make_beverage):
    # 안쪽 함수의 값과 설명에 "우유 한 겹"만 더한다 — 나머지는 그대로 넘긴다.
    def wrapped():
        cost, desc = make_beverage()
        return cost + 500, desc + " + 우유"
    return wrapped


def with_syrup(make_beverage):
    def wrapped():
        cost, desc = make_beverage()
        return cost + 300, desc + " + 시럽"
    return wrapped


@with_syrup
@with_milk
def espresso():
    return 3000, "에스프레소"


if __name__ == "__main__":
    # @with_syrup(@with_milk(espresso)) 가 겹겹이 적용되어 값과 설명이 누적된다.
    cost, desc = espresso()
    assert cost == 3800
    assert desc == "에스프레소 + 우유 + 시럽"

    print("structural_patterns: 모든 단언 통과")
