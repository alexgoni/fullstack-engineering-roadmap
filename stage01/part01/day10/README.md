# Day 10 - List and Collections

Day 10의 목표는 배열의 길이 고정 한계를 넘어, 값을 동적으로 추가하고 조회할 수 있는 `List`를 익히는 것입니다.

## Learning Goals

- 배열과 `List`의 차이를 이해한다.
- `List<T>`와 `ArrayList<T>`의 기본 사용법을 익힌다.
- `add()`, `get()`, `size()`, `remove()`를 사용할 수 있다.
- `for-each`로 `List`의 값을 순회할 수 있다.
- 객체를 `List`에 담아 다룰 수 있다.

## Concepts

### Array vs List

배열은 한 번 만들어지면 길이가 고정됩니다.

```java
String[] languages = new String[3];
```

`List`는 필요할 때 값을 추가하거나 제거할 수 있습니다.

```java
List<String> languages = new ArrayList<>();

languages.add("Java");
languages.add("Spring");
```

### Import

`List`와 `ArrayList`는 `java.lang`에 있는 class가 아니기 때문에 `import`가 필요합니다.

```java
import java.util.ArrayList;
import java.util.List;
```

### List Type

```java
List<String> languages = new ArrayList<>();
```

위 코드는 `String` 값만 담는 `List`를 만듭니다.

```text
List<String>       = String을 담는 List 타입
languages          = 변수 이름
new ArrayList<>()  = ArrayList 객체 생성
```

`<String>`은 이 List가 어떤 타입의 값을 담을지 알려줍니다.

`<>`는 angle brackets라고 부릅니다. Java의 generic 문법에서 어떤 타입을 담을지 표현할 때 사용합니다.

```java
List<String>
```

위 코드는 `String`을 담는 `List`라는 뜻입니다.

오른쪽의 빈 `<>`는 diamond operator라고 부릅니다.

```java
new ArrayList<>()
```

왼쪽에 이미 `List<String>`이라는 타입 정보가 있으므로, Java가 오른쪽의 `ArrayList`도 `String`을 담는다고 추론합니다.

```java
List<String> languages = new ArrayList<String>(); // OK
List<String> languages = new ArrayList<>();       // OK, common style
List<String> languages = new ArrayList();         // raw type, avoid
```

### List and ArrayList

`List`와 `ArrayList`는 둘 다 `java.util` package에 있습니다. 둘은 다른 package로 분리된 것이 아니라, 역할이 다릅니다.

```text
List      = interface type
ArrayList = class type, List의 구현체
```

`List`는 목록이 가져야 할 기능의 약속입니다.

```text
add()
get()
size()
remove()
```

`ArrayList`는 그 약속을 실제로 구현한 class입니다.

그래서 보통 변수는 interface 타입으로 두고, 실제 객체는 구현 class로 만듭니다.

```java
List<String> languages = new ArrayList<>();
```

이렇게 쓰면 사용하는 코드는 `List`의 기능에 의존하고, 실제 저장 방식인 `ArrayList`에는 덜 묶입니다.

하나의 interface를 여러 class가 구현할 수 있습니다.

```text
List
ArrayList
LinkedList
Vector
```

따라서 `List`와 구현체의 관계는 1:N으로 볼 수 있습니다.

### Add, Get, Size, Remove

`List`는 method로 값을 다룹니다.

```java
languages.add("Java");
languages.get(0);
languages.size();
languages.remove("Java");
```

배열의 길이는 `array.length`로 읽었지만, `List`의 크기는 `list.size()` method로 읽습니다.

`remove()`는 값 기준 삭제와 index 기준 삭제가 모두 가능합니다.

```java
languages.remove("Spring"); // value 기준 삭제
languages.remove(1);        // index 기준 삭제
```

`ArrayList` 기준으로 둘 다 보통 시간 복잡도는 `O(n)`입니다. 값 기준 삭제는 먼저 값을 찾는 과정이 있고, index 기준 삭제는 해당 위치 뒤의 값들을 앞으로 당기는 과정이 있습니다.

### For-Each

`List`도 배열처럼 `for-each`로 순회할 수 있습니다.

```java
for (String language : languages) {
    System.out.println(language);
}
```

`List`가 `for-each`로 순회될 수 있는 이유는 `Iterable`을 구현하기 때문입니다.

개념적으로는 다음 흐름과 비슷합니다.

```java
Iterator<String> iterator = languages.iterator();

while (iterator.hasNext()) {
    String language = iterator.next();
    System.out.println(language);
}
```

JavaScript의 `for...of`와 비슷하게, 순회 가능한 대상에서 값을 하나씩 꺼내는 감각으로 이해할 수 있습니다.

### Object List

`List`에는 primitive type을 직접 넣을 수 없지만, 객체 타입은 담을 수 있습니다.

```java
List<Book> books = new ArrayList<>();

books.add(new Book("Clean Code"));
```

여러 객체를 하나의 목록으로 다룰 수 있기 때문에, 이후 Book Rental 도메인을 구현할 때 중요한 기본기가 됩니다.

primitive 값을 `List`에 담고 싶으면 wrapper class를 사용합니다.

```java
List<int> numbers = new ArrayList<>();     // compile error
List<Integer> numbers = new ArrayList<>(); // OK
```

Java가 `int`와 `Integer` 사이를 자동으로 변환해주는 것을 autoboxing, unboxing이라고 부릅니다.

```java
numbers.add(10);             // int -> Integer
int first = numbers.get(0);  // Integer -> int
```

### Object Printing

객체를 `System.out.println()`에 바로 넣으면 `toString()` 결과가 출력됩니다.

```java
System.out.println(languages);
```

`ArrayList`는 `toString()`이 보기 좋게 구현되어 있어서 다음처럼 출력됩니다.

```text
[Java, Spring, SQL]
```

직접 만든 class는 `toString()`을 따로 정의하지 않으면 `패키지.클래스명@해시값` 같은 기본 표현이 출력될 수 있습니다.

## Exercises

### 1. ListDrill

`List<String>`을 직접 만들고 `add()`, `get()`, `size()`, `remove()`를 사용해 봅니다.

### 2. ListDemo

문자열 목록을 만들고 값을 추가, 조회, 삭제, 순회합니다.

### 3. BookListDemo

`Book` 객체 여러 개를 `List`에 담고 상태를 출력합니다.

## Checklist

- [x] 배열과 `List`의 차이를 설명할 수 있다.
- [x] `List<String>`과 `new ArrayList<>()`의 의미를 설명할 수 있다.
- [x] `add()`, `get()`, `size()`, `remove()`를 사용할 수 있다.
- [x] `List`를 `for-each`로 순회할 수 있다.
- [x] 객체를 `List`에 담아 다룰 수 있다.

## Questions

- 배열 대신 `List`를 쓰면 좋은 상황은 언제일까?
- `List<String>`에서 `<String>`은 어떤 의미일까?
- `List`의 크기는 왜 `length`가 아니라 `size()`로 읽을까?
- `List<Book>`은 어떤 값을 담을 수 있을까?
- `new ArrayList<>()`에서 오른쪽 `<>`가 비어 있어도 되는 이유는 무엇일까?
- `List<int>`가 안 되고 `List<Integer>`를 써야 하는 이유는 무엇일까?
- `List`와 `ArrayList`는 각각 어떤 역할일까?

## Answers

### 1. 배열 대신 `List`를 쓰면 좋은 상황

길이가 고정되어 있지 않은 목록 객체가 필요할 때 `List`를 사용하면 좋습니다.

### 2. `List<String>`에서 `<String>`의 의미

이 `List`가 `String` 값으로 채워질 것이라는 뜻입니다.

```java
List<String> languages = new ArrayList<>();
```

위 코드는 `String`만 담는 `List`를 만듭니다.

### 3. `new ArrayList<>()`에서 오른쪽 `<>`가 비어 있어도 되는 이유

왼쪽에 이미 `List<String>`이라는 타입 정보가 있기 때문에 Java가 오른쪽 타입을 추론할 수 있습니다.

### 4. `List<int>`가 안 되고 `List<Integer>`를 써야 하는 이유

`List<T>`의 `T` 자리에는 primitive type이 아니라 reference type이 와야 합니다.

`int`는 primitive type이므로 사용할 수 없고, `Integer`라는 wrapper class를 사용해야 합니다.

### 5. `List`와 `ArrayList`의 역할

`List`는 interface 타입이고, 목록이 가져야 할 기능의 약속입니다.

`ArrayList`는 그 약속을 실제로 구현한 class입니다.
