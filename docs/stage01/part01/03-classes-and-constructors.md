# 클래스와 생성자

화면 여러 곳에 라벨을 표시할 때마다 빈 문구를 검사하고 대괄호를 붙인다고 해 봅시다. 한 곳에서 검사를 빼먹으면 빈 라벨이 생깁니다. 라벨을 만들고 표시하는 규칙을 한곳에 두면 사용하는 쪽에서는 문구만 전달하면 됩니다.

## 클래스가 정하는 것과 객체마다 달라지는 것

클래스는 객체가 기억할 값인 **필드**와 그 값을 다루는 동작인 **메서드**를 정의합니다. 같은 클래스로 만든 객체를 각각 인스턴스라고 부릅니다. 라벨마다 문구는 달라도 문구를 표시하는 방법은 같습니다.

`new`로 인스턴스를 만들 때 **생성자**가 초기 상태를 정합니다. TypeScript의 `constructor`에 해당하며 Java에서는 클래스와 이름이 같고 반환 타입을 쓰지 않습니다. 생성자가 빈 문구를 거부하면 이후 메서드는 유효한 문구가 있다는 전제에서 동작할 수 있습니다.

패키지는 클래스의 소속을 나타냅니다. 패키지가 다르면 이름이 같은 클래스도 서로 다른 타입입니다.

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

`this.text = text`에서 왼쪽은 현재 객체의 필드, 오른쪽은 생성자가 받은 문구입니다. `first.display()`와 `second.display()`가 각자 자신의 필드를 읽으므로 결과가 다릅니다.

## 회고

- TypeScript는 object literal(`{}`)로 객체를 가볍게 만들 수 있지만, Java는 class를 먼저 정의하고 `new`로 instance를 만드는 흐름이 기본이다.
- constructor에서 값을 검증하지 않으면 `null`이나 blank 값처럼 유효하지 않은 상태의 객체가 만들어질 수 있고, 이후 `NullPointerException` 같은 runtime error로 이어질 수 있다.
- field를 `private`으로 두면 외부에서 상태에 직접 접근하거나 변경하는 것을 막고, class가 열어둔 method를 통해서만 값을 읽거나 상태를 바꾸게 만들 수 있다.
