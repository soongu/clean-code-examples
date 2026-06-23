"""생성 패턴 대조 — 파이썬에서는 빌더와 싱글톤이 언어 기능으로 녹는다.

Java 에서는 인자가 많으면 빌더 클래스를, 인스턴스를 하나만 두려면 싱글톤을 만들었다.
파이썬은 ① 키워드 인자 + 기본값이 빌더의 일을 대신하고, ② 모듈이 곧 싱글톤이다.
"패턴은 언어가 부족한 자리를 메우는 우회로이기도 하다"를 보여 주는 대조다.
"""


# ① 빌더 대신 키워드 인자 + 기본값.
# Java 는 토핑마다 .cheese().bacon() 을 불렀지만, 파이썬은 넣을 것만 이름을 준다.
class Pizza:
    def __init__(self, size=12, cheese=False, pepperoni=False,
                 mushroom=False, onion=False, bacon=False):
        self.size = size
        self.cheese = cheese
        self.mushroom = mushroom
        self.bacon = bacon


# ② 싱글톤 대신 모듈 — 모듈은 처음 import 될 때 한 번만 평가되고 그 뒤로 캐시된다.
#    그래서 모듈 수준 변수는 별도 장치 없이 "전 프로그램에서 하나"가 된다.
_settings = {}


def set_setting(key, value):
    _settings[key] = value


def get_setting(key):
    return _settings.get(key)


if __name__ == "__main__":
    # 빌더 없이도 "넣을 토핑만 이름을 불러" 조립한다.
    pizza = Pizza(size=12, cheese=True, bacon=True)
    assert pizza.size == 12
    assert pizza.cheese is True
    assert pizza.bacon is True
    assert pizza.mushroom is False

    # 모듈 상태는 어디서 읽든 같은 하나다(모듈 = 싱글톤).
    set_setting("theme", "dark")
    assert get_setting("theme") == "dark"

    print("creational_patterns: 모든 단언 통과")
