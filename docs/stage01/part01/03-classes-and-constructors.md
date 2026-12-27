# 클래스와 생성자

## 같은 클래스로 만든 두 객체가 서로 다른 값을 가지는 이유는 뭘까요?

클래스는 객체가 가질 필드와 행동을 정의합니다. `new`를 호출할 때마다 새로운 인스턴스가 생기고 생성자가 초기 상태를 정합니다. 여기서는 한 파일에서 실행할 수 있도록 `main` 안에 작은 클래스를 선언합니다.

### 실행 예제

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

`this.text`는 현재 객체의 필드이고 오른쪽 `text`는 생성자가 받은 인자입니다. 생성자는 클래스와 이름이 같고 반환 타입을 쓰지 않습니다. TypeScript의 `constructor`에 해당합니다.

`text == null`이 참이면 `||` 뒤의 메서드 호출을 생략합니다. 제목이 공백뿐이어도 예외가 발생하므로 유효하지 않은 인스턴스가 호출자에게 반환되지 않습니다.

패키지는 클래스의 소속입니다. 같은 이름의 클래스도 패키지가 다르면 서로 다른 타입입니다. [선언 문법](../notes/java-declaration-syntax.md)에서 파일 단위로 클래스를 선언하는 방법을 볼 수 있습니다.

## 직접 해보기

새 라벨에 공백만 넘겨 보세요. 오류가 발생한 줄과 생성자를 호출한 줄을 스택 트레이스에서 각각 찾아보세요.

## 회고

- TypeScript는 object literal(`{}`)로 객체를 가볍게 만들 수 있지만, Java는 class를 먼저 정의하고 `new`로 instance를 만드는 흐름이 기본이다.
- constructor에서 값을 검증하지 않으면 `null`이나 blank 값처럼 유효하지 않은 상태의 객체가 만들어질 수 있고, 이후 `NullPointerException` 같은 runtime error로 이어질 수 있다.
- field를 `private`으로 두면 외부에서 상태에 직접 접근하거나 변경하는 것을 막고, class가 열어둔 method를 통해서만 값을 읽거나 상태를 바꾸게 만들 수 있다.
