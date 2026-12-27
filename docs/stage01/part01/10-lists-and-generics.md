# List와 제네릭

신청자가 계속 늘거나 취소하는 명단을 배열로 관리하면 실제 인원과 배열의 길이를 따로 관리해야 합니다. 빈자리가 없으면 더 큰 배열로 옮겨야 하고, 중간에 한 명이 빠지면 뒤의 이름을 당겨야 합니다.

## 목록의 동작과 구현

`List`는 순서가 있는 목록에서 어떤 동작을 사용할 수 있는지 정하는 인터페이스입니다. `ArrayList`는 내부 배열로 이 동작을 구현하고 공간이 부족하면 배열을 늘립니다. `size()`는 현재 등록한 요소의 수를 돌려줍니다.

`List<String> names = new ArrayList<>();`에서 왼쪽은 변수로 사용할 수 있는 기능을 정하고, 오른쪽은 실제로 만들 객체를 정합니다. 왼쪽에도 `ArrayList<String>`을 쓸 수 있습니다. 목록의 공통 기능만 쓴다면 `List`로 선언해 두면 구현을 바꿀 때 사용하는 코드를 그대로 유지하기 쉽습니다.

## 제네릭으로 요소 타입 지정하기

명단에 문자열만 들어간다는 규칙을 `List<String>`으로 표현하면 정수를 추가하는 실수를 컴파일할 때 발견할 수 있습니다. `get()`으로 꺼낸 값도 바로 `String`으로 사용할 수 있습니다.

`new ArrayList<>()`의 `<>`는 컴파일러가 이 선언에서 요소 타입을 추론하도록 합니다. 정수를 담을 때는 타입 인수로 참조 타입이 필요하므로 `List<Integer>`를 씁니다.

## 실행 예제

클래스 선언 앞에 두 타입을 가져오는 구문을 추가합니다.

```java
import java.util.ArrayList;
import java.util.List;
```

다음 코드는 `main` 안에서 실행합니다.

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

`List<Integer>`에서는 삭제할 대상을 지정하는 방식에 주의하세요. `remove(1)`은 인덱스 1을, `remove(Integer.valueOf(1))`은 값 1을 지정합니다.
