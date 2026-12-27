# 배열과 null

배열을 가리키는 변수와 배열 안의 각 요소는 별개의 값을 가집니다. `new String[2]`는 두 칸짜리 배열을 만들고 각 칸을 `null`로 초기화합니다.

## 실행 예제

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

`int` 배열의 기본값은 `0`, `boolean` 배열은 `false`입니다. `names`에는 두 칸이 있고 첫 칸에만 빈 문자열을 넣었습니다. 그래서 `names.length`는 2, `names[0].length()`는 0입니다. 두 번째 칸은 여전히 `null`입니다.

| `names`의 값    | `names.length`       | `names[0]`                     |
| --------------- | -------------------- | ------------------------------ |
| `null`          | NullPointerException | NullPointerException           |
| `new String[0]` | 0                    | ArrayIndexOutOfBoundsException |
| `new String[1]` | 1                    | `null`                         |

마지막 행에서 `names[0]`을 출력하면 `null`이 보입니다. 여기에 `length()`를 호출하면 `NullPointerException`이 발생합니다.

## 직접 해보기

첫 번째 문자열의 길이를 안전하게 출력하는 조건을 작성해 보세요. 표의 세 경우와 빈 문자열이 든 경우를 각각 테스트하세요.
