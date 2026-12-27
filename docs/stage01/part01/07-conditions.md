# 조건문과 논리 연산자

`if`와 `else if`는 위에서부터 조건을 검사해 처음 참이 된 분기만 실행합니다. 어떤 조건도 만족하지 않으면 `else`가 실행됩니다.

## 실행 예제

```java
boolean loggedIn = true;
boolean admin = false;

if (loggedIn && admin) {
    System.out.println("admin");
} else if (loggedIn) {
    System.out.println("user");
} else {
    System.out.println("login required");
}
```

실행 결과

```text
user
```

관리자 분기는 로그인과 관리자 권한을 모두 요구합니다. 예제에서는 `loggedIn`만 참이므로 두 번째 분기에서 `user`를 출력합니다.

`&&`는 양쪽이 모두 참일 때, `||`는 하나 이상 참일 때 참입니다. `!`는 참과 거짓을 뒤집습니다.

TypeScript에서는 문자열을 `if (name)`처럼 조건으로 쓸 수 있습니다. Java에서는 `name != null && !name.isEmpty()`처럼 참과 거짓을 판별하는 식이 필요합니다. `name`이 `null`이면 왼쪽 조건이 거짓이므로 `isEmpty()` 호출을 건너뜁니다.

## 직접 해보기

두 변수의 네 가지 조합에 대해 출력을 예상하세요. 로그인 여부만 검사하는 조건을 맨 앞으로 옮기면 어떤 경우에 결과가 달라질까요?
