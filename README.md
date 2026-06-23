# clean-code-examples

클린 코드 & 디자인 패턴 과목의 학습용 저장소다. 인스타그램 같은 누적 도메인을 관통하지 않고,
**"지저분한 Before"와 "깨끗한 After"를 한 쌍씩** 두어 원리의 효과가 눈에 보이게 한다.
그리고 그 변환이 **행동을 바꾸지 않았음**을 같은 JUnit 테스트가 Before/After 양쪽에서
통과하는 것으로 증명한다.

## 빌드 · 테스트

```bash
./gradlew test
```

- Java 17 + JUnit 5
- 디자인 패턴·SOLID의 고전 어휘가 정적 타입 언어에서 가장 선명하므로 Java를 주축으로 둔다.
- 함수형 패러다임에서 모습이 달라지는 결정적 자리에만 `src/main/python/`으로 한 줄씩 대조한다.

## 패키지 구조

```
src/main/java/cleancode/
├── naming/         # A-1: 의도를 드러내는 이름 · 헝가리안 표기법 · 매직 넘버
│   ├── intention/  #   Step 1: 의도를 드러내는 이름
│   ├── encoding/   #   Step 2: 헝가리안 표기법 · 타입 접두사 폐기
│   └── magicnumber/#   Step 3: 매직 넘버 → 이름 있는 상수
├── comments/       # A-1: 주석의 진실
│   ├── misleading/ #   Step 4: 거짓말하는 주석 vs 좋은 주석
│   └── codeoverdocs/#  Step 5: 설명은 주석이 아니라 코드로
└── formatting/     # A-1: 코드 포매팅
    └── vertical/   #   Step 6: 수직 밀집도 · 개념적 거리
```

`.editorconfig`는 Step 7("팀 컨벤션")의 학습 자료다 — 포매팅을 개인 취향이 아니라
저장소가 강제한다.
