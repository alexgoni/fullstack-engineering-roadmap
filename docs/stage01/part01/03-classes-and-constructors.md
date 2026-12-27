# 클래스와 생성자

클래스는 객체가 저장할 값과 수행할 동작을 정의합니다. `new Label("Java")`를 실행하면 `Label` 인스턴스가 생기고 생성자가 그 객체의 `text` 필드를 초기화합니다.

## 실행 예제

```java
class Label {
    private final String text;

    Label(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("empty label");
        }
        this.text = text;
    }

    String display() {
        return "[" + text + "]";
    }
}

Label first = new Label("Java");
Label second = new Label("SQL");
System.out.println(first.display());
System.out.println(second.display());
```

실행 결과

```text
[Java]
[SQL]
```

`first`와 `second`는 같은 `display()` 메서드를 사용하지만 각자 자신의 `text`를 읽습니다. `this.text = text`에서 왼쪽은 현재 객체의 필드, 오른쪽은 생성자의 매개변수입니다.

Java의 생성자는 클래스와 이름이 같고 반환 타입을 쓰지 않습니다. TypeScript의 `constructor`처럼 객체를 만들 때 필요한 검사를 한곳에 둘 수 있습니다. 이 예제에서는 라벨이 `null`이거나 공백뿐이면 생성을 거부합니다.

패키지는 클래스의 소속을 나타냅니다. 패키지가 다르면 이름이 같은 클래스도 서로 다른 타입입니다.

## 직접 해보기

새 라벨에 공백만 넘겨 보세요. 오류가 발생한 줄과 생성자를 호출한 줄을 스택 트레이스에서 각각 찾아보세요.

## 회고

- TypeScript는 object literal(`{}`)로 객체를 가볍게 만들 수 있지만, Java는 class를 먼저 정의하고 `new`로 instance를 만드는 흐름이 기본이다.
- constructor에서 값을 검증하지 않으면 `null`이나 blank 값처럼 유효하지 않은 상태의 객체가 만들어질 수 있고, 이후 `NullPointerException` 같은 runtime error로 이어질 수 있다.
- field를 `private`으로 두면 외부에서 상태에 직접 접근하거나 변경하는 것을 막고, class가 열어둔 method를 통해서만 값을 읽거나 상태를 바꾸게 만들 수 있다.
