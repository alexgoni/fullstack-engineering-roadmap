# 조건문과 논리 연산자

## 관리자도 로그인한 사용자인데 어떤 조건을 먼저 검사해야 할까요?

`if / else if / else`는 위에서부터 처음 참이 되는 분기만 실행합니다. 넓은 범위의 조건을 먼저 두면 더 구체적인 조건에 도달하지 못할 수 있습니다.

### 실행 예제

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

`&&`는 두 조건이 모두 참인 경우, `||`는 하나 이상 참인 경우에 참입니다. `!`는 결과를 뒤집습니다. `==`는 비교에, `=`는 대입에 씁니다.

TypeScript의 `if (name)`처럼 문자열을 직접 조건으로 쓸 수 없습니다. Java에서는 `name != null && !name.isEmpty()`처럼 불리언 식을 작성합니다. 왼쪽이 거짓이면 오른쪽은 평가되지 않아 `null`에서 메서드를 호출하지 않습니다.

여기서는 화면에 표시할 문구만 고릅니다. 실제 서비스에서 접근 권한은 서버에서도 검증해야 합니다.

## 직접 해보기

두 변수의 네 가지 조합에 대해 출력을 예상하세요. 로그인 여부만 검사하는 조건을 맨 앞으로 옮기면 어떤 경우에 결과가 달라질까요?
