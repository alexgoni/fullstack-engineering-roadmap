# 배열과 null

신청자 이름을 받을 자리를 두 칸 마련해도 아직 신청자가 한 명도 없을 수 있습니다. 배열의 길이만 보면 첫 번째 이름을 바로 읽어도 될 것 같지만, 칸이 있다는 사실만으로 그 안에 문자열이 있다고 보장할 수는 없습니다.

## 배열의 존재, 길이와 요소의 값

Java는 배열을 만들 때 요소 타입에 따라 각 칸을 초기화합니다. `int`는 `0`, `boolean`은 `false`, `String` 같은 참조 타입은 `null`로 시작합니다. 빈 문자열 `""`은 길이가 0인 문자열 객체이고, `null`은 가리키는 객체가 없는 상태입니다.

첫 문자열의 길이를 구하려면 배열이 있는지, 첫 칸이 있는지, 그 칸에 문자열이 들어 있는지를 순서대로 확인합니다.

| `names`의 값    | `names.length`       | `names[0]`                     |
| --------------- | -------------------- | ------------------------------ |
| `null`          | NullPointerException | NullPointerException           |
| `new String[0]` | 0                    | ArrayIndexOutOfBoundsException |
| `new String[1]` | 1                    | `null`                         |

마지막 행에서 `names[0]`을 출력하면 `null`이 보입니다. 여기에 `length()`를 호출하면 `NullPointerException`이 발생합니다.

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

배열의 길이는 2입니다. 첫 칸에는 빈 문자열을 넣었으므로 `length()`가 0을 반환하고, 두 번째 칸은 초기값인 `null`을 유지합니다.
