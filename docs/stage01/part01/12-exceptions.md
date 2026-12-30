# 오류와 예외 처리

메서드는 작업에 실패했다는 사실을 알 수 있어도, 다시 시도할지 사용자에게 안내할지까지 결정하기는 어렵습니다. Java의 예외 처리 기능을 사용하면 실패를 감지한 메서드에서 예외를 발생시키고, 대응 방법을 아는 호출자가 처리할 수 있습니다.

## 컴파일 오류와 실행 중 발생하는 예외

| 코드 | 결과 | 이유 |
| --- | --- | --- |
| `Integer.parseInt(123)` | 컴파일 오류 | 인수 하나를 받는 이 메서드는 `String`을 요구합니다. |
| `Integer.parseInt("hello")` | `NumberFormatException` | 문자열을 정수로 변환할 수 없습니다. |
| `Integer.parseInt("123")` | `123` 반환 | 정수로 변환할 수 있는 문자열입니다. |

## 예외의 발생과 전파

`throw`는 예외 객체를 던져 현재 작업을 중단합니다. Java는 발생 지점에서 시작해 해당 예외를 받을 수 있는 `catch`를 찾습니다. 현재 메서드에서 찾지 못하면 호출한 메서드로 거슬러 올라갑니다. 이 과정을 **예외 전파**라고 합니다.

`throws`는 메서드 선언부에 적으며, 어떤 예외가 호출자에게 전달될 수 있는지 알립니다. 선언 자체가 예외를 발생시키거나 처리하지는 않습니다.

## 예외 계층 구조

Java에서 `throw`로 던질 수 있는 모든 객체의 공통 상위 타입은 `Throwable`입니다. 아래는 주요 타입의 상속 관계입니다.

```text
Throwable
├── Error
│   ├── OutOfMemoryError
│   └── StackOverflowError
└── Exception
    ├── IOException
    ├── SQLException
    └── RuntimeException
        ├── NullPointerException
        ├── IllegalArgumentException
        │   └── NumberFormatException
        ├── IllegalStateException
        ├── ArithmeticException
        └── IndexOutOfBoundsException
            └── ArrayIndexOutOfBoundsException
```

`catch (Exception e)`는 `Exception` 아래의 모든 하위 타입을 잡을 수 있습니다. `Error`는 별도 계층이므로 이 블록에서 잡히지 않습니다.

## Checked Exception과 Unchecked Exception

두 종류 모두 실행 중에 발생합니다. 차이는 컴파일러가 호출자에게 처리 방법을 명시하도록 요구하는지에 있습니다.

| 구분 | 대표 타입 | 호출자의 의무 |
| --- | --- | --- |
| Checked | `IOException`, `SQLException` | `catch`로 처리하거나 메서드에 `throws`를 선언합니다. |
| Unchecked | `NumberFormatException`, `IllegalArgumentException` | 처리하거나 선언하지 않아도 컴파일할 수 있습니다. |

`Exception` 계층에서 `RuntimeException`과 그 하위 타입은 Unchecked이고, 나머지는 Checked입니다. `Exception`과 별도 계층인 `Error`와 그 하위 타입도 Unchecked입니다.

## try, catch, finally의 실행 흐름

- `try`에서 예외가 발생하면 블록에 남은 문장을 건너뜁니다.
- `catch`는 위에서부터 검사해 예외 타입과 일치하거나 그 부모 타입을 받는 첫 번째 블록만 실행합니다. 부모 타입을 먼저 쓰면 뒤의 하위 타입에 도달할 수 없어 컴파일 오류가 발생합니다.
- `finally`는 `try`나 `catch`에서 `return`으로 메서드를 끝내거나 예외가 밖으로 전파될 때도 실행됩니다. 블록 뒤에 일반 문장으로 적은 코드는 이런 경우 실행되지 않습니다.