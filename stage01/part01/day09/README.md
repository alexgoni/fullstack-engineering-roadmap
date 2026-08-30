# Day 09 - Enum

Day 09의 목표는 정해진 선택지 중 하나를 표현할 때 `enum`을 사용하는 감각을 익히는 것입니다.

## Learning Goals

- `enum`이 정해진 값의 집합을 표현한다는 것을 이해한다.
- `boolean`으로 표현하기 어려운 여러 상태를 `enum`으로 표현할 수 있다.
- 문자열 상태값보다 `enum`이 더 안전한 이유를 이해한다.
- `enum` 값을 비교할 때 `==`를 사용할 수 있다는 것을 이해한다.
- enum을 선언하는 위치와 파일 분리 기준을 이해한다.
- enum과 `switch`를 함께 사용하는 기본 문법을 이해한다.

## Concepts

### Enum

`enum`은 정해진 선택지들을 하나의 타입으로 묶는 문법입니다.

```java
public enum BookStatus {
    AVAILABLE,
    RENTED,
    LOST
}
```

`BookStatus` 타입의 값은 위에 선언된 값 중 하나만 가질 수 있습니다.

```java
BookStatus status = BookStatus.AVAILABLE;
```

위 코드는 다음처럼 읽습니다.

```text
BookStatus           = 변수 타입
status               = 변수 이름
BookStatus.AVAILABLE = BookStatus enum에 정의된 enum constant
```

### Enum Type and Enum Constants

Java에서 enum은 제한된 형태의 class처럼 동작합니다.

```java
public enum BookStatus {
    AVAILABLE,
    RENTED,
    LOST
}
```

`BookStatus`는 enum 타입이고, `BookStatus.AVAILABLE`은 `BookStatus` 타입의 미리 정해진 값입니다.

```text
BookStatus           = enum type
BookStatus.AVAILABLE = enum constant
status               = BookStatus 타입의 변수
```

개념적으로는 다음과 비슷하게 볼 수 있습니다.

```java
public final class BookStatus {
    public static final BookStatus AVAILABLE = new BookStatus();
    public static final BookStatus RENTED = new BookStatus();
    public static final BookStatus LOST = new BookStatus();

    private BookStatus() {
    }
}
```

완전히 같은 코드는 아니지만, enum constant가 `static final`처럼 미리 준비된 고정 값이라는 감각을 잡는 데 도움이 됩니다.

enum 값은 직접 `new`로 만들 수 없습니다.

```java
BookStatus status = new BookStatus(); // compile error
```

가능한 값은 enum에 선언된 constant뿐입니다.

### Where to Declare Enum

enum은 여러 위치에 선언할 수 있습니다.

여러 class에서 공유하는 enum은 보통 별도 파일에 둡니다.

```java
// BookStatus.java
public enum BookStatus {
    AVAILABLE,
    RENTED,
    LOST
}
```

`public enum BookStatus`라면 파일 이름은 `BookStatus.java`여야 합니다.

특정 class 안에서만 강하게 의미가 있는 enum은 nested enum으로 둘 수도 있습니다.

```java
public class Book {
    public enum Status {
        AVAILABLE,
        RENTED,
        LOST
    }
}
```

이 경우 사용할 때는 class 이름을 함께 적습니다.

```java
Book.Status status = Book.Status.AVAILABLE;
```

한 파일 안에서만 사용하는 작은 enum은 `public` 없이 같은 파일에 둘 수도 있습니다.

```java
public class BookWithStatus {
    private BookStatus status;
}

enum BookStatus {
    AVAILABLE,
    RENTED,
    LOST
}
```

정리하면 다음과 같습니다.

```text
여러 class에서 공유하는 enum -> 별도 파일의 public enum
특정 class에 강하게 묶인 enum -> nested enum
한 파일 예제에서만 쓰는 enum -> package-private enum
```

### Why Not Boolean

`boolean`은 두 가지 상태만 표현할 수 있습니다.

```java
private boolean rented;
```

책 상태가 `대여 가능`, `대여 중`, `분실`처럼 세 가지 이상이면 `boolean` 하나로는 자연스럽게 표현하기 어렵습니다.

```java
private BookStatus status;
```

### Why Not String

문자열로 상태를 표현할 수도 있지만 오타에 약합니다.

```java
String status = "RENTED";
String wrongStatus = "RENNTED";
```

`enum`을 사용하면 정해진 값만 사용할 수 있으므로 컴파일 시점에 실수를 더 빨리 발견할 수 있습니다.

```java
BookStatus status = BookStatus.RENTED;
```

### Enum Comparison

`enum` 값은 보통 `==`로 비교합니다.

```java
if (status == BookStatus.AVAILABLE) {
    System.out.println("book can be rented");
}
```

### Enum and Switch

enum은 정해진 값 중 하나이기 때문에 `switch`와 함께 쓰기 좋습니다.

```java
BookStatus status = BookStatus.LOST;

switch (status) {
    case AVAILABLE:
        System.out.println("book can be rented");
        break;
    case RENTED:
        System.out.println("book is already rented");
        break;
    case LOST:
        System.out.println("book is lost");
        break;
}
```

`switch (status)`에서 이미 `status`가 `BookStatus` 타입이라는 것을 알고 있으므로, 전통적인 enum `switch`의 `case`에는 타입 이름을 붙이지 않습니다.

```java
case AVAILABLE:
```

다음처럼 쓰지 않습니다.

```java
case BookStatus.AVAILABLE: // compile error in traditional enum switch
```

`case` 안의 중괄호는 선택사항입니다. 간단한 출력이나 대입만 있다면 보통 중괄호 없이 작성합니다.

```java
case AVAILABLE:
    System.out.println("book can be rented");
    break;
```

`break`는 해당 `case` 실행 후 `switch`를 빠져나가기 위해 사용합니다. 전통적인 `switch`에서는 `break`가 없으면 아래 `case`까지 이어서 실행될 수 있습니다.

`default`는 선택사항입니다. enum의 모든 값을 `case`로 처리했다면 생략할 수 있습니다.

```java
switch (status) {
    case AVAILABLE:
        System.out.println("book can be rented");
        break;
    case RENTED:
        System.out.println("book is already rented");
        break;
    case LOST:
        System.out.println("book is lost");
        break;
    default:
        System.out.println("unknown status");
        break;
}
```

## Exercises

### 1. EnumDrill

`enum` 값을 직접 변수에 담고 비교하며 문법에 익숙해집니다.

### 2. EnumDemo

`enum` 값을 변수에 담고 비교하는 흐름을 확인합니다.

### 3. BookStatusDemo

`Book`의 상태를 `boolean` 대신 `BookStatus`로 표현하는 흐름을 확인합니다.

## Checklist

- [x] `enum`이 정해진 선택지의 집합이라는 것을 설명할 수 있다.
- [x] `boolean`보다 `enum`이 적합한 상황을 설명할 수 있다.
- [x] 문자열 상태값보다 `enum`이 안전한 이유를 설명할 수 있다.
- [x] `enum` 값을 `==`로 비교할 수 있다는 것을 이해했다.

## Questions

- `BookStatus` 타입의 값으로 아무 문자열이나 넣을 수 없는 이유는 무엇일까?
- `boolean rented`보다 `BookStatus status`가 더 적합한 상황은 언제일까?
- 문자열로 상태를 표현하면 어떤 문제가 생길 수 있을까?
- `BookStatus status = BookStatus.AVAILABLE;`에서 왼쪽 `BookStatus`와 오른쪽 `BookStatus.AVAILABLE`은 각각 어떤 의미일까?
- enum 값을 `if`에서 비교할 때는 보통 어떤 연산자를 사용할까?
- enum은 어느 위치에 선언할 수 있을까?
- enum을 `switch`에서 사용할 때 `case BookStatus.AVAILABLE`이 아니라 `case AVAILABLE`로 쓰는 이유는 무엇일까?

## Answers

### 1. enum을 쓰기 좋은 상황

고유한 상태를 표현하고 싶고, 가능한 case가 여러 개로 정해져 있을 때 사용하기 좋습니다.

예를 들어 책 상태가 `AVAILABLE`, `RENTED`, `LOST`처럼 정해져 있다면 `enum`으로 표현할 수 있습니다.

### 2. `BookStatus status = BookStatus.AVAILABLE;`

왼쪽 `BookStatus`는 변수의 타입입니다.

오른쪽 `BookStatus.AVAILABLE`은 `BookStatus` enum 타입에 정의된 enum constant입니다.

```java
BookStatus status = BookStatus.AVAILABLE;
```

위 코드는 `BookStatus` 타입의 `status` 변수에 `AVAILABLE` 상태값을 넣는다는 뜻입니다.

### 3. `boolean rented`보다 `BookStatus status`가 더 적합한 경우

상태를 true/false 두 가지로만 표현하기 어려울 때 `enum`이 더 적합합니다.

```text
AVAILABLE
RENTED
LOST
```

처럼 상태가 세 가지 이상이거나, 각 상태에 이름을 명확하게 붙이고 싶을 때 사용할 수 있습니다.

### 4. 문자열 상태값보다 enum이 안전한 이유

문자열은 오타가 나도 단순 문자열로 취급될 수 있습니다.

```java
String status = "AVAILBLE";
```

반면 enum은 선언된 값만 사용할 수 있기 때문에 오타를 컴파일 시점에 발견할 수 있습니다.

```java
BookStatus status = BookStatus.AVAILBLE; // compile error
```

### 5. enum 값 비교

enum 값을 `if`에서 비교할 때는 보통 `==`를 사용합니다.

```java
if (status == BookStatus.AVAILABLE) {
    System.out.println("book can be rented");
}
```

`switch`는 비교 연산자가 아니라, enum 값에 따라 여러 갈래로 나누는 분기 문법입니다.

### 6. enum 선언 위치

enum은 별도 파일의 top-level enum, class 안의 nested enum, 같은 파일 안의 package-private enum으로 선언할 수 있습니다.

여러 class에서 공유하는 enum이라면 별도 파일의 `public enum`으로 두는 것이 자연스럽습니다.

### 7. enum switch의 case 문법

`switch (status)`에서 이미 `status`가 `BookStatus` 타입이라는 것을 알고 있기 때문에, 전통적인 enum `switch`의 `case`에는 enum 타입 이름을 생략하고 constant 이름만 씁니다.

```java
case AVAILABLE:
```
