# record와 값 비교

`record`는 객체를 구성하는 값들을 중심으로 클래스를 선언하는 문법입니다. 일반 클래스에서 필드를 추가하면 생성자, 접근자, 값 비교 로직도 함께 수정해야 합니다. `record`는 선언부에 적은 구성 요소를 기준으로 이 코드를 자동으로 제공합니다.

```java
record BookInfo(String title, int price) {}
```

`title`과 `price`가 이 레코드의 **구성 요소**입니다. 각 값은 `private final` 필드에 저장되며, `new BookInfo("Clean Code", 30000)`으로 객체를 만들고 `title()`과 `price()`로 값을 읽습니다.

## 객체의 동일성과 값의 동등성

같은 제목과 가격으로 `BookInfo` 객체를 두 번 만들면 서로 다른 두 객체가 같은 값을 표현합니다.

```java
BookInfo a = new BookInfo("Clean Code", 30000);
BookInfo b = new BookInfo("Clean Code", 30000);

System.out.println(a == b);      // false
System.out.println(a.equals(b)); // true
```

`==`는 두 변수가 같은 객체를 가리키는지 확인합니다. 레코드의 기본 `equals()`는 두 객체가 같은 레코드 타입이고 각 구성 요소의 값이 같은지 확인합니다. `hashCode()`도 구성 요소를 바탕으로 계산하며, 기본 `toString()`은 `BookInfo[title=Clean Code, price=30000]`처럼 타입 이름과 구성 요소를 보여 줍니다.

이 차이는 타입을 선택하는 기준이 됩니다. 제목과 가격이 같으면 같은 정보로 다뤄도 되는 조회 결과에는 `record`가 잘 맞습니다. 같은 책을 두 권 보유하고 각각의 대여 상태를 계속 변경해야 한다면 각 권을 구분하고 상태를 관리하는 일반 클래스가 자연스럽습니다.

## 얕은 불변성과 방어적 복사

`final`은 필드에 한 번 저장한 값을 다시 대입할 수 없게 합니다. 필드에 리스트의 참조가 들어 있다면 고정되는 것은 그 참조입니다. 리스트 자체가 수정을 허용하면 요소는 여전히 바뀔 수 있습니다. 이를 **얕은 불변성**이라고 합니다.

`record Library(List<String> books) {}`에 수정 가능한 리스트를 전달하면 원본과 `library.books()`가 같은 리스트를 가리킵니다. 생성 당시의 목록을 유지하려면 생성자에서 `List.copyOf()`로 **방어적 복사**를 할 수 있습니다.

```java
import java.util.List;

record Library(List<String> books) {
    Library {
        books = List.copyOf(books);
    }
}
```

- 원본 리스트에 책을 추가해도 이미 만든 `Library`의 목록은 그대로입니다.
- `library.books().add(...)`처럼 반환된 목록을 직접 수정하면 `UnsupportedOperationException`이 발생합니다.

`List.copyOf()`는 각 요소의 참조를 그대로 사용합니다. 여기서는 문자열이 불변이라 제목도 바뀌지 않습니다. 수정 가능한 객체를 요소로 담으면 그 객체의 상태 변경은 양쪽 목록에서 모두 보입니다.

## 간결한 생성자와 필드 초기화

위의 `Library { ... }`는 매개변수 목록을 생략한 **간결한 생성자(Compact Constructor)**입니다. 구성 요소와 같은 이름의 매개변수가 암묵적으로 주어집니다. 생성자 본문에서 입력값을 검사하거나 가공할 수 있고, 본문이 정상적으로 끝나면 컴파일러가 각 매개변수의 최종 값을 필드에 저장합니다.

같은 동작을 매개변수와 필드 할당까지 명시한 생성자로 풀어 쓰면 두 변수의 차이가 드러납니다.

```java
Library(List<String> books) {
    books = List.copyOf(books); // 매개변수 재할당
    this.books = books;         // 필드 최초 할당
}
```

첫 줄의 `books`는 생성자가 받은 매개변수입니다. 두 번째 줄에서야 `final` 필드인 `this.books`에 처음으로 값이 들어갑니다. 이후에는 생성자 안에서도, 다른 메서드에서도 이 필드에 다시 대입할 수 없습니다.

간결한 생성자에서는 컴파일러가 필드 할당을 담당하므로 본문에 `this.books = books;`를 직접 쓰면 컴파일 오류가 발생합니다.
