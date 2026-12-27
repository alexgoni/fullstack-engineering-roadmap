# List와 제네릭

## 목록 길이가 실행 중에 달라지면 어떻게 관리할까요?

Java 배열은 길이가 고정됩니다. `List`는 순서가 있는 목록의 동작을 정의하는 인터페이스이고 `ArrayList`는 요소를 추가하거나 삭제할 수 있는 구현체입니다. TypeScript의 `string[]`처럼 담을 값의 타입도 지정합니다.

`List`와 `ArrayList`는 JDK 표준 라이브러리입니다. 아래 두 줄은 클래스 선언 앞에 둡니다.

```java
import java.util.ArrayList;
import java.util.List;
```

### 실행 예제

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

정수 1, 10, 20을 담은 목록 두 개를 만드세요. 한쪽에서는 인덱스 1을, 다른 쪽에서는 값 1을 삭제하고 남은 요소를 비교하세요.

## 직접 해보기

정수 10, 1, 20을 담고 앞에 1을 한 번 더 추가하세요. 값으로 삭제할 때와 인덱스로 삭제할 때 결과가 다르도록 삭제 대상을 직접 정해 보세요.
