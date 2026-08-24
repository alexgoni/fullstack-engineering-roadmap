# Day 04 - Methods and Encapsulation

Day 04의 목표는 객체의 상태를 외부에서 직접 바꾸지 않고, 의미 있는 method를 통해서만 변경하게 만드는 감각을 익히는 것입니다.

## Learning Goals

- encapsulation이 왜 필요한지 이해한다.
- field를 `private`으로 두는 이유를 설명한다.
- getter와 setter를 구분한다.
- 무조건적인 setter보다 의도가 드러나는 method를 사용한다.
- method 안에서 상태 변경 규칙을 보호한다.

## Concepts

### Package

Day 04 예제는 Day 03의 `Book` class와 이름이 겹치지 않도록 package를 명시합니다.

```java
package stage01.part01.day04;
```

Java에서는 package까지 포함한 이름으로 class를 구분합니다.

```text
stage01.part01.day03.Book
stage01.part01.day04.Book
```

그래서 두 class의 단순 이름이 모두 `Book`이어도 서로 다른 class입니다.

### Encapsulation

Encapsulation은 객체의 내부 상태를 숨기고, 외부에는 필요한 method만 열어두는 방식입니다.

```java
private boolean rented;
```

위 field를 외부에서 직접 바꿀 수 없게 두면, `Book` class가 자신의 대여 규칙을 직접 지킬 수 있습니다.

### Getter

getter는 외부에 값을 읽을 수 있게 열어주는 method입니다.

```java
public String getTitle() {
    return title;
}

public boolean isRented() {
    return rented;
}
```

`boolean` 값을 읽는 getter는 보통 `getRented()`보다 `isRented()`처럼 씁니다.

### Setter

setter는 외부에서 값을 변경할 수 있게 열어주는 method입니다.

```java
public void setRented(boolean rented) {
    this.rented = rented;
}
```

하지만 도메인 객체에서는 setter를 무조건 만들지 않는 것이 좋습니다. 위 setter가 있으면 외부에서 대여 규칙을 거치지 않고 상태를 바꿀 수 있습니다.

### Intention-Revealing Method

상태를 바꾸는 method는 단순히 값을 넣는 이름보다, 행동의 의도가 드러나는 이름이 좋습니다.

```java
public void rent() {
    if (rented) {
        throw new IllegalStateException("book is already rented");
    }

    rented = true;
}
```

```java
public void returnBook() {
    if (!rented) {
        throw new IllegalStateException("book is not rented");
    }

    rented = false;
}
```

이렇게 하면 상태 변경 규칙이 객체 안에 남습니다.

```text
나쁜 흐름:
외부 코드 -> book.setRented(true)

좋은 흐름:
외부 코드 -> book.rent() -> Book이 대여 가능 여부를 확인
```

## Exercises

### 1. EncapsulationDemo

`Book` 객체의 상태를 method를 통해 변경합니다.

### 2. InvalidStateDemo

잘못된 상태 변경을 시도하고 예외를 확인합니다.

## Checklist

- [x] encapsulation의 의미를 설명할 수 있다.
- [x] field를 `private`으로 두는 이유를 설명할 수 있다.
- [x] getter와 setter의 차이를 설명할 수 있다.
- [x] setter를 무조건 만들지 않는 이유를 설명할 수 있다.
- [x] `rent()`와 `returnBook()`이 상태 변경 규칙을 보호한다는 것을 이해했다.

## Questions

- `setRented(true)`보다 `rent()`가 더 나은 이유는 무엇일까?
- `title`에는 getter가 있는데 setter는 없는 이유는 무엇일까?
- 객체의 상태 변경 규칙이 외부 코드에 흩어지면 어떤 문제가 생길까?

## Answers

### 1. `private` field를 쓰는 이유

외부에서 객체의 상태값을 열어둔 통로 외의 방식으로 변경하지 못하게 하기 위해서입니다.

### 2. `setRented(boolean rented)`보다 `rent()` / `returnBook()`이 더 좋은 이유

`setRented(boolean rented)`는 단순히 field 값을 바꾸지만, `rent()`와 `returnBook()`은 대여와 반납이라는 도메인 행동을 표현합니다. 또한 method 내부에서 현재 상태를 검증할 수 있기 때문에 객체가 자신의 규칙을 직접 지킬 수 있습니다.

### 3. `IllegalArgumentException`과 `IllegalStateException`

`IllegalArgumentException`은 method나 constructor에 전달된 인자값이 잘못되었을 때 사용합니다.

`IllegalStateException`은 인자값의 문제가 아니라, 객체의 현재 상태에서 해당 행동을 수행하면 안 될 때 사용합니다.
