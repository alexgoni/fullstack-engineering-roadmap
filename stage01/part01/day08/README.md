# Day 08 - Arrays and Null

Day 08의 목표는 배열이 객체라는 점을 바탕으로, 배열과 `null`이 만나는 상황을 이해하는 것입니다.

## Learning Goals

- 배열 변수가 배열 객체를 가리키는 참조라는 것을 이해한다.
- 배열 변수 자체가 `null`이 될 수 있다는 것을 이해한다.
- primitive 배열과 reference 배열의 기본값 차이를 이해한다.
- `NullPointerException`이 언제 발생하는지 설명할 수 있다.

## Concepts

### Array Variable and Array Object

배열 변수는 배열 객체 자체를 직접 담는 것이 아니라, 배열 객체를 가리키는 참조를 가집니다.

```java
String[] names = new String[3];
```

위 코드에서 `names`는 길이 3짜리 `String` 배열 객체를 가리킵니다.

### Null Array Reference

배열도 참조 타입이기 때문에 배열 변수에는 `null`을 넣을 수 있습니다.

```java
String[] names = null;
```

이 상태는 `names`가 아무 배열 객체도 가리키지 않는다는 뜻입니다.

```java
names.length
```

처럼 배열 객체가 있어야 읽을 수 있는 값에 접근하면 `NullPointerException`이 발생합니다.

### Default Values

`new Type[length]`로 배열을 만들면 각 칸은 타입별 기본값으로 채워집니다.

```java
int[] numbers = new int[3];       // 0
boolean[] checks = new boolean[3]; // false
String[] names = new String[3];   // null
```

primitive type 배열은 각 타입의 기본값으로 채워집니다.

```text
int     -> 0
double  -> 0.0
boolean -> false
char    -> '\u0000'
```

reference type 배열은 각 칸의 기본값이 `null`입니다.

```java
String[] names = new String[3];

System.out.println(names[0]); // null
```

### Null Check

`null`일 수 있는 참조는 사용하기 전에 확인할 수 있습니다.

```java
if (names != null) {
    System.out.println(names.length);
}
```

## Exercises

### 1. ArrayDefaultValueDemo

primitive 배열과 reference 배열의 기본값 차이를 확인합니다.

### 2. NullArrayDemo

`null`인 배열 참조에 접근했을 때 발생하는 예외를 확인합니다.

## Checklist

- [x] 배열 변수가 배열 객체를 가리키는 참조라는 것을 설명할 수 있다.
- [x] 배열 변수 자체가 `null`일 수 있다는 것을 설명할 수 있다.
- [x] `new int[3]`, `new boolean[3]`, `new String[3]`의 기본값을 설명할 수 있다.
- [x] `NullPointerException`이 언제 발생하는지 설명할 수 있다.

## Questions

- `String[] names = null;`은 어떤 상태를 의미할까?
- `new String[3]`을 만들었을 때 각 칸의 기본값은 무엇일까?
- `names.length`에서 `NullPointerException`이 발생하는 경우는 언제일까?

## Answers

### 1. `String[] names = null;`

`names` 변수가 아무 배열 객체도 가리키지 않는 상태입니다.

배열 객체가 있는 것이 아니라, 배열을 가리켜야 할 참조 변수의 값이 `null`인 상태입니다.

### 2. `new String[3]`의 기본값

`String`은 reference type이므로 각 칸의 기본값은 `null`입니다.

```text
names[0] = null
names[1] = null
names[2] = null
```

### 3. `names.length`에서 `NullPointerException`이 발생하는 경우

`names`가 `null`이면 `names.length`에서 `NullPointerException`이 발생합니다.

`length`를 읽으려면 실제 배열 객체가 있어야 하는데, `names`가 아무 배열 객체도 가리키지 않기 때문입니다.
