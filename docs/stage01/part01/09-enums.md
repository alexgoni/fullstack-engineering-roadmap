# enum으로 상태 표현하기

`boolean rented`만으로는 대여 가능한 책과 분실된 책을 구별할 수 없습니다. `enum`으로 가능한 상태를 정의하면 각 책의 현재 상태를 하나의 값으로 표현할 수 있습니다. 문자열로 상태를 저장하면 분실을 표현할 수 있지만 `"LOST"`와 `"L0ST"`처럼 오타가 섞인 값도 컴파일을 통과합니다.

## 허용되는 상태와 처리할 동작

`enum`은 가능한 값을 이름으로 나열해 하나의 타입으로 만듭니다. TypeScript의 문자열 리터럴 유니온처럼 선택지를 제한합니다. Java에서는 각 열거 상수가 고유한 객체이므로 `==`로 비교할 수 있습니다. 문자열 `"LOST"`와 열거 상수 `Status.LOST`는 타입이 다릅니다.

각 상태에 맞는 값을 하나씩 구할 때는 `switch` 식을 사용할 수 있습니다. 모든 열거 상수를 명시하고 `default`를 생략하면 상태를 추가했을 때 컴파일러가 빠진 분기를 알려 줍니다.

상태를 정의하는 일과 상태 변경을 허용하는 일은 별개입니다. 분실된 책의 대여를 막으려면 대여 메서드에서 현재 상태를 검사해야 합니다.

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

`LOST`와 `AVAILABLE`은 서로 다른 상수이므로 비교 결과는 `false`입니다. `switch` 식은 `LOST`에 해당하는 문구를 반환합니다.

`Status`는 참조 타입이라 `null`을 대입할 수 있습니다. 이때 `status == Status.AVAILABLE`은 `false`이고, 위 `switch` 식은 `NullPointerException`을 던집니다.
