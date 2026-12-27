# 배열과 null

## 배열이 없을 때와 배열 안의 값이 없을 때는 어떻게 다를까요?

`int`는 기본 타입이지만 `int[]`는 배열 객체를 가리키는 참조 타입입니다. `String`과 `String[]` 모두 `null`을 가질 수 있습니다. 배열의 존재 여부와 각 칸의 값은 따로 확인합니다.

### 실행 예제

```java
int[] numbers = new int[1];
boolean[] checks = new boolean[1];
String[] names = new String[2];
names[0] = "";

System.out.println(numbers[0]);
System.out.println(checks[0]);
System.out.println(names.length);
System.out.println(names[0].length());
System.out.println(names[1]);
```

실행 결과

```text
0
false
2
0
null
```

배열의 각 칸은 요소 타입에 맞는 기본값으로 초기화됩니다. 반면 메서드 안의 지역 변수는 사용 전에 직접 값을 할당해야 합니다. 배열은 `length` 필드, 문자열은 `length()` 메서드로 길이를 읽습니다.

| `names`의 값    | `names.length`       | `names[0]`                     |
| --------------- | -------------------- | ------------------------------ |
| `null`          | NullPointerException | NullPointerException           |
| `new String[0]` | 0                    | ArrayIndexOutOfBoundsException |
| `new String[1]` | 1                    | `null`                         |

마지막 경우에 `names[0]`을 출력할 수는 있지만, 그 값에서 `length()`를 호출하면 `NullPointerException`이 발생합니다.

## 직접 해보기

첫 번째 문자열의 길이를 안전하게 출력하는 조건을 작성해 보세요. 표의 세 경우와 빈 문자열이 든 경우를 각각 테스트하세요.
