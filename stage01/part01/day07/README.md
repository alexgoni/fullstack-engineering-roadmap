# Day 07 - Conditions and Branching

Day 07의 목표는 값이나 상태에 따라 다른 코드를 실행하는 조건문을 익히는 것입니다.

## Learning Goals

- `if`, `else if`, `else`의 실행 흐름을 이해한다.
- 비교 연산자로 조건식을 만들 수 있다.
- 논리 연산자 `&&`, `||`, `!`를 사용할 수 있다.
- 조건문의 순서가 결과에 영향을 준다는 것을 이해한다.

## Concepts

### If

`if`는 조건식이 `true`일 때만 block 안의 코드를 실행합니다.

```java
if (score >= 90) {
    System.out.println("A");
}
```

### Else If

`else if`는 앞의 조건이 `false`였을 때 다음 조건을 검사합니다.

```java
if (score >= 90) {
    System.out.println("A");
} else if (score >= 80) {
    System.out.println("B");
}
```

### Else

`else`는 위 조건들이 모두 `false`일 때 실행됩니다.

```java
if (loggedIn) {
    System.out.println("welcome");
} else {
    System.out.println("login required");
}
```

### Comparison Operators

비교 연산자는 결과가 `boolean`입니다.

```text
==  같다
!=  다르다
>   크다
>=  크거나 같다
<   작다
<=  작거나 같다
```

### Logical Operators

논리 연산자는 여러 조건을 조합합니다.

```text
&&  둘 다 true일 때 true
||  둘 중 하나라도 true이면 true
!   true와 false를 반대로 바꿈
```

## Exercises

### 1. ConditionQuizDrill

조건문을 직접 작성하며 `if`, `else if`, `else`, 비교 연산자, 논리 연산자를 익힙니다.

### 2. GradeDemo

점수에 따라 등급이 나뉘는 흐름을 확인합니다.

### 3. LoginAccessDemo

여러 boolean 값을 조합하는 조건문을 확인합니다.

## Checklist

- [x] `if`, `else if`, `else`의 실행 흐름을 설명할 수 있다.
- [x] 비교 연산자의 결과가 `boolean`이라는 것을 설명할 수 있다.
- [x] `&&`, `||`, `!`를 사용해 조건을 조합할 수 있다.
- [x] 조건문의 순서가 왜 중요한지 설명할 수 있다.

## Questions

- `else if`는 언제 검사될까?
- `score >= 80`을 `score >= 90`보다 먼저 쓰면 왜 문제가 될 수 있을까?
- `loggedIn && admin`은 어떤 경우에만 `true`일까?
- `weekend || holiday`는 어떤 경우에 `true`일까?
- `!banned`는 `banned` 값이 어떨 때 `true`일까?

## Answers

### 1. `else if`가 검사되는 시점

앞의 `if` 또는 `else if` 조건이 `false`였을 때 다음 `else if` 조건을 검사합니다.

### 2. 조건문의 순서가 중요한 이유

조건문은 위에서 아래로 검사하고, 처음으로 `true`가 된 block 하나만 실행합니다.

예를 들어 `score`가 `95`일 때 `score >= 80`을 먼저 검사하면 그 조건을 통과해버리기 때문에, 그 아래의 `score >= 90`은 검사되지 않습니다. 그래서 점수 등급처럼 조건 범위가 겹칠 때는 더 구체적인 조건을 먼저 두어야 합니다.

### 3. `loggedIn && admin`

`loggedIn`과 `admin`이 둘 다 `true`일 때만 `true`입니다.

### 4. `weekend || holiday`

`weekend` 또는 `holiday` 중 하나라도 `true`이면 `true`입니다.

### 5. `!banned`

`banned`가 `false`일 때 `!banned`는 `true`입니다.

Java에서 `!`는 boolean 값을 반대로 바꾸는 연산자입니다. JavaScript의 `!!value`처럼 truthy/falsy 값을 boolean으로 바꾸는 용도로는 사용하지 않습니다.
