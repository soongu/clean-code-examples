"""DIP 의 Python 대조 — 인터페이스 선언 없이 '덕 타이핑'으로 같은 방향을 잡는다.

Java 에서는 OrderRepository 라는 인터페이스(약속)를 명시적으로 선언하고 implements 한다.
Python 에는 그런 선언이 없다. "save 와 count 메서드를 가진 무엇이든" 받아 쓰면 그게 곧 약속이다.
선언은 사라졌지만 원칙은 그대로다 — 고수준(OrderService)은 구체 클래스가 아니라
'저장소처럼 행동하는 무엇'에만 기댄다(생성자로 주입받는다).
"""


class OrderService:
    """고수준 정책 — 구체 저장소를 직접 만들지 않고 바깥에서 주입받는다."""

    def __init__(self, repository):
        self.repository = repository

    def place(self, item):
        self.repository.save(item)

    def order_count(self):
        return self.repository.count()


class InMemoryOrderRepository:
    """저수준 구체 — save / count '모양'만 맞으면 인터페이스 선언 없이도 끼워진다."""

    def __init__(self):
        self._items = []

    def save(self, item):
        self._items.append(item)

    def count(self):
        return len(self._items)


if __name__ == "__main__":
    service = OrderService(InMemoryOrderRepository())
    service.place("책")
    service.place("펜")
    print(service.order_count())  # 2
