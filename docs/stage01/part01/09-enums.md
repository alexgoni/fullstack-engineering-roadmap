# enum으로 상태 표현하기

`boolean rented`만으로는 대여 가능한 책과 분실된 책을 구별할 수 없습니다. `enum`으로 가능한 상태를 정의하면 각 책에 한 번에 하나의 상태를 지정할 수 있습니다.

## 실행 예제

```java
enum Status { AVAILABLE, RENTED, LOST }

Status status = Status.LOST;
System.out.println(status == Status.AVAILABLE);
String message = switch (status) {
    case AVAILABLE -> "대여 가능";
    case RENTED -> "대여 중";
    case LOST -> "분실";
};
System.out.println(message);
```

실행 결과

```text
false
분실
```

`status`는 `LOST`를 가리키므로 `AVAILABLE`과의 비교 결과는 `false`입니다. `switch` 식은 해당 상태에 맞는 문구를 반환합니다.

TypeScript의 문자열 리터럴 유니온처럼 허용되는 선택지를 제한할 수 있습니다. Java의 열거 상수는 각각 고유한 객체이므로 `==`로 비교합니다. 문자열 `"LOST"`는 `Status.LOST`와 타입이 다릅니다.

`Status`는 참조 타입이라 `null`을 대입할 수 있습니다. 이때 `status == Status.AVAILABLE`은 `false`이고, 예제의 `switch`는 `NullPointerException`을 던집니다. [Book](../../../projects/bookrental/Book.java)은 생성자에서 초기 상태를 `AVAILABLE`로 지정합니다.

## 직접 해보기

예약 상태를 추가하고 기존 `switch` 식을 컴파일해 보세요. 새 상태를 처리할 분기를 추가하기 전과 후의 차이를 확인하세요.
