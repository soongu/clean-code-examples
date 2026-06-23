# A-1 Step 2: 같은 "발음 가능하고 일관된 이름" 원리, 표기 관습만 다르다.
# Java는 camelCase, Python은 snake_case(PEP 8)를 쓴다.


def build_labels(tags):
    return ["#" + tag for tag in tags]


# Java:   List<String> buildLabels(List<String> tags)   // camelCase
# Python: def build_labels(tags):                        // snake_case
# 표기 관습은 언어마다 다르지만, "타입 접두사(strTag) 없이 의도를 드러낸다"는 원리는 같다.

if __name__ == "__main__":
    print(build_labels(["개발", "일상", "여행"]))
