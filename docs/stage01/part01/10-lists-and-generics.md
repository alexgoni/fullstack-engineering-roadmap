# List와 제네릭

요소 수가 바뀌는 목록에는 `ArrayList`를 쓸 수 있습니다. `List`는 순서가 있는 목록의 동작을 정의하는 인터페이스이고 `ArrayList`는 그 구현체 중 하나입니다.

`List<String>`의 `String`은 목록에 담을 요소의 타입입니다. `new ArrayList<>()`의 `<>`는 컴파일러가 왼쪽 선언에서 요소 타입을 추론한다는 뜻입니다.

두 타입 모두 `java.util` 패키지에 있습니다. 클래스 선언 앞에 다음 두 줄을 추가합니다.

```java
import java.util.ArrayList;
import java.util.List;
```

## 실행 예제

```java
List<String> names = new ArrayList<>();
names.add("Java");
names.add("Spring");
names.add("SQL");
System.out.println(names.remove("Spring"));
System.out.println(names.get(1));
System.out.println(names.size());
for (String name : names) {
    System.out.println(name);
}
```

실행 결과

```text
true
SQL
2
Java
SQL
```

`remove("Spring")`은 일치하는 첫 요소를 삭제하고 `true`를 반환합니다. 뒤에 있던 `"SQL"`이 인덱스 1로 이동해 `get(1)`의 결과가 되고, `size()`는 2로 줄어듭니다.

정수 목록은 `List<Integer>`로 선언합니다. `remove(1)`은 인덱스 1을, `remove(Integer.valueOf(1))`은 값 1을 지정합니다.

## 직접 해보기

정수 1, 10, 20을 순서대로 담은 목록 두 개를 만드세요. 한쪽에서는 인덱스 1을, 다른 쪽에서는 값 1을 삭제하고 남은 요소를 비교하세요.
