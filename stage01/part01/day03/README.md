# Day 03 - Class and Constructor

Day 03의 목표는 Java에서 class로 상태와 행동을 묶고, constructor로 유효한 객체를 만드는 방법을 익히는 것입니다.

## Learning Goals

- class가 상태와 행동을 함께 표현한다는 것을 이해한다.
- field, constructor, method의 역할을 구분한다.
- `new` 키워드로 객체를 생성한다.
- constructor에서 잘못된 값을 막는다.
- `private` field와 public method의 기본 감각을 익힌다.

## Concepts

### Class

class는 객체를 만들기 위한 설계도입니다.

```java
public class Book {
    private String title;
    private String author;
}
```

`Book` class는 책 객체가 어떤 상태를 가질 수 있는지 정의합니다.

### Field

field는 객체가 가지는 상태입니다.

```java
private String title;
private String author;
private boolean rented;
```

### Constructor

constructor는 객체가 생성될 때 실행되는 특별한 메서드입니다.

```java
public Book(String title, String author) {
    if (title == null || title.isBlank()) {
        throw new IllegalArgumentException("title must not be blank");
    }

    if (author == null || author.isBlank()) {
        throw new IllegalArgumentException("author must not be blank");
    }

    this.title = title;
    this.author = author;
    this.rented = false;
}
```

constructor의 중요한 역할은 객체가 처음부터 유효한 상태로 만들어지게 하는 것입니다.

`new Book()`처럼 필요한 parameter를 빼고 호출하면 컴파일 에러가 납니다. 하지만 `new Book(null, "Author")`처럼 reference type 자리에 `null`을 넣는 것은 컴파일될 수 있으므로, constructor에서 직접 막아야 합니다.

### Method

method는 객체가 할 수 있는 행동입니다.

```java
public void rent() {
    if (rented) {
        throw new IllegalStateException("book is already rented");
    }

    rented = true;
}
```

method는 단순히 값을 바꾸는 곳이 아니라, 상태 변경 규칙을 지키는 곳입니다.

### `this`

`this`는 현재 객체 자신을 가리킵니다.

```java
this.title = title;
```

왼쪽의 `this.title`은 객체의 field이고, 오른쪽의 `title`은 constructor parameter입니다.

### Package and Classpath

Day 03 예제는 이제 명시적인 `package` 선언을 사용합니다.

```java
package stage01.part01.day03;

public class Book {
}
```

`package stage01.part01.day03;`는 이 class가 `stage01.part01.day03`이라는 이름 공간에 속한다는 뜻입니다.

`BookDemo`에서 `Book`을 `import` 없이 사용할 수 있는 이유는 두 class가 같은 package에 있기 때문입니다.

```text
day03/
  Book.java
  BookDemo.java
```

```powershell
javac stage01/part01/day03/Book.java stage01/part01/day03/BookDemo.java
java stage01.part01.day03.BookDemo
```

`classpath`는 `javac`와 `java`가 class를 찾는 검색 경로입니다. 별도로 지정하지 않으면 보통 현재 디렉터리(`.`)를 기준으로 찾습니다.

package를 사용하면 class 이름은 package까지 포함한 전체 이름으로 구분됩니다.

```text
stage01.part01.day03.Book
stage01.part01.day04.Book
```

그래서 Day 03에도 `Book`이 있고 Day 04에도 `Book`이 있어도, package가 다르면 서로 다른 class로 인식됩니다.

처음에는 이렇게 기억합니다.

```text
package
-> class의 논리적 소속

classpath
-> javac/java가 class를 찾는 검색 경로

default package
-> package 선언이 없는 이름 없는 package. 학습 초반에는 편하지만 class가 늘어나면 이름 충돌이 생기기 쉽다.
```

### `java.lang` and Basic Exceptions

`String`, `System`, `IllegalArgumentException`, `IllegalStateException` 같은 class는 `java.lang` package에 있습니다. `java.lang`은 Java가 자동으로 import하기 때문에 별도 import 없이 사용할 수 있습니다.

```java
String title = "Effective Java";
System.out.println(title);
throw new IllegalArgumentException("title must not be blank");
```

`IllegalArgumentException`은 잘못된 argument가 들어왔을 때 사용합니다.

```java
new Book("", "Joshua Bloch");
```

`IllegalStateException`은 객체의 현재 상태상 허용되지 않는 행동을 하려고 할 때 사용합니다.

```java
book.rent();
book.rent();
```

처음에는 이렇게 구분합니다.

```text
잘못된 입력값
-> IllegalArgumentException

잘못된 상태 변경
-> IllegalStateException
```

## Exercises

### 1. BookDemo

`Book` 객체를 만들고 상태를 출력합니다.

```powershell
cd D:\workspace\fullstack-engineering-roadmap
javac stage01\part01\day03\Book.java stage01\part01\day03\BookDemo.java
java stage01.part01.day03.BookDemo
```

## Checklist

- [x] class와 객체의 차이를 설명할 수 있다.
- [x] field, constructor, method의 역할을 구분할 수 있다.
- [x] `new Book(...)`이 객체 생성이라는 것을 이해했다.
- [x] constructor에서 잘못된 값을 막을 수 있다.
- [x] `this`가 현재 객체 자신을 의미한다는 것을 이해했다.
- [x] default package와 classpath의 기본 관계를 이해했다.
- [x] `IllegalArgumentException`과 `IllegalStateException`의 기본 차이를 이해했다.

## Questions

- TypeScript object literal과 Java class 기반 객체 생성은 어떻게 다를까?
- constructor에서 값 검증을 하지 않으면 어떤 문제가 생길까?
- 객체의 field를 `private`으로 두면 어떤 장점이 있을까?

## Retrospective

- TypeScript는 object literal(`{}`)로 객체를 가볍게 만들 수 있지만, Java는 class를 먼저 정의하고 `new`로 instance를 만드는 흐름이 기본이다.
- constructor에서 값을 검증하지 않으면 `null`이나 blank 값처럼 유효하지 않은 상태의 객체가 만들어질 수 있고, 이후 `NullPointerException` 같은 runtime error로 이어질 수 있다.
- field를 `private`으로 두면 외부에서 상태에 직접 접근하거나 변경하는 것을 막고, class가 열어둔 method를 통해서만 값을 읽거나 상태를 바꾸게 만들 수 있다.
