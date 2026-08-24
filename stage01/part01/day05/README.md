# Day 05 - Static

Day 05의 목표는 instance에 속한 값과 class 자체에 속한 값을 구분하는 것입니다.

## Learning Goals

- instance field와 static field의 차이를 이해한다.
- instance method와 static method의 차이를 이해한다.
- `static` member를 class 이름으로 호출하는 이유를 이해한다.
- `main` method가 `static`인 이유를 감각적으로 이해한다.

## Concepts

### Instance Field

instance field는 객체마다 따로 가지는 값입니다.

```java
private int count = 0;
```

`Counter` 객체를 두 개 만들면 각 객체는 자기만의 `count` 값을 가집니다.

### Static Field

static field는 객체마다 따로 생기는 값이 아니라, class에 하나만 존재하는 값입니다.

```java
private static int totalCount = 0;
```

`Counter` 객체가 여러 개 있어도 `totalCount`는 `Counter` class에 하나만 있습니다.

### Instance Method

instance method는 특정 객체를 기준으로 호출합니다.

```java
first.increase();
second.increase();
```

이때 `count`는 각각의 객체 안에서 따로 증가합니다.

### Static Method

static method는 특정 객체가 아니라 class를 기준으로 호출합니다.

```java
Counter.getTotalCount();
```

`getTotalCount()`는 특정 `Counter` 객체 하나의 값이 아니라, `Counter` class 전체가 공유하는 값을 읽습니다.

## Exercises

### 1. StaticDemo

`first`와 `second`의 `count`가 따로 증가하는지 확인합니다.

### 2. Shared Total Count

`Counter.getTotalCount()`가 모든 `Counter` 객체의 증가 횟수를 함께 세는지 확인합니다.

## Checklist

- [x] instance field는 객체마다 따로 존재한다는 것을 설명할 수 있다.
- [x] static field는 class에 하나만 존재한다는 것을 설명할 수 있다.
- [x] instance method와 static method의 호출 방식을 구분할 수 있다.
- [x] `Counter.getTotalCount()`를 객체가 아니라 class 이름으로 호출하는 이유를 설명할 수 있다.

## Questions

- `first.getCount()`와 `second.getCount()`의 결과가 다른 이유는 무엇일까?
- `Counter.getTotalCount()`는 왜 두 객체의 증가 횟수를 모두 반영할까?
- static field를 아무 곳에나 많이 쓰면 어떤 문제가 생길 수 있을까?

## Answers

### 1. static field와 instance field의 차이

static field는 class가 소유하는 값이고, instance field는 instance가 각각 소유하는 값입니다.

### 2. `Counter.getTotalCount()`를 class 이름으로 호출하는 이유

`getTotalCount()`는 static method입니다. 특정 `Counter` 객체 하나의 상태가 아니라 `Counter` class가 공유하는 값을 읽기 때문에 class 이름으로 호출하는 것이 자연스럽습니다.

### 3. static method 안에서 instance field를 바로 사용할 수 없는 이유

instance field는 객체가 생성된 뒤에 객체마다 따로 존재하는 값입니다. 그런데 static method는 객체 없이 class 이름만으로도 호출할 수 있으므로, 어떤 객체의 instance field를 사용해야 하는지 알 수 없습니다.

### 4. final이 붙은 변수의 특징

final이 붙은 변수는 한 번 값이 정해지면 다른 값으로 다시 대입할 수 없습니다. 그래서 바뀌면 안 되는 기준값이나 상수를 표현할 때 자주 사용합니다.
