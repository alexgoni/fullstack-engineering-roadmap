# enum으로 상태 표현하기

## 대여 여부만 저장하던 시스템에 분실 상태를 추가한다면?

`boolean rented`만으로는 대여 가능한 책과 분실된 책을 구별할 수 없습니다. 두 플래그를 쓰면 대여 중이면서 분실된 상태도 만들 수 있습니다. 한 번에 한 상태만 허용할 때는 `enum`이 적합합니다.

### 실행 예제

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

TypeScript의 문자열 리터럴 유니온처럼 선택지를 제한합니다. Java의 열거 상수는 실행 중에도 고유한 객체로 존재하므로 `==`로 비교할 수 있습니다. `"LOST"`는 문자열이어서 `Status` 변수에 직접 대입할 수 없습니다.

### null도 대입할 수 있나요?

`Status`는 참조 타입이므로 가능합니다. `status`가 `null`이면 `status == Status.LOST`는 거짓이고 `status.equals(Status.LOST)`는 예외를 던집니다. 위 `switch`도 `null`을 처리하지 않습니다.

여기서는 한 메서드에서만 쓰도록 선언했습니다. [BookStatus](../../../projects/bookrental/BookStatus.java)는 여러 클래스에서 공유하므로 별도 파일에 둡니다. [Book](../../../projects/bookrental/Book.java)은 생성 시 초기 상태를 정하고 메서드에서 허용되는 전환을 검사합니다.

## 직접 해보기

예약 중인 상태를 하나 추가해 보세요. 문구를 고르는 switch 식에 새 분기를 넣기 전에 컴파일러가 어떤 문제를 알려 주는지 확인하세요.
