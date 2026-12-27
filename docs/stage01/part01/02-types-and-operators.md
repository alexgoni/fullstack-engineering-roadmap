# 변수, 타입과 연산자

## 평균을 double에 담았는데 왜 소수점이 사라질까요?

Java는 계산에 참여하는 두 값의 타입에 따라 나눗셈 방식을 결정합니다. TypeScript의 `number`에 익숙하다면 결과를 저장할 변수와 계산에 쓰이는 피연산자의 타입을 구분해 보세요.

### 실행 예제

```java
int total = 275;
int count = 3;
double a = total / count;
double b = (double) total / count;

System.out.println(a);
System.out.println(b);
System.out.println(total % count);
```

실행 결과

```text
91.0
91.66666666666667
2
```

첫 번째 계산은 정수 나눗셈을 끝낸 뒤 `91`을 `91.0`으로 변환합니다. 두 번째 계산은 `total`을 먼저 실수로 변환합니다. `%`는 나머지를 구합니다.

| 기본 타입                      | 쓰임                  | 예시                           |
| ------------------------------ | --------------------- | ------------------------------ |
| `byte`, `short`, `int`, `long` | 정수                  | `long views = 3_000_000_000L;` |
| `float`, `double`              | 실수                  | `float rate = 0.5F;`           |
| `char`                         | UTF-16 코드 단위 하나 | `char grade = 'A';`            |
| `boolean`                      | 참과 거짓             | `boolean active = true;`       |

`int`의 최댓값은 2,147,483,647입니다. 숫자 사이의 밑줄은 가독성을 높이고 끝의 `L`은 정수 리터럴을 `long`으로 지정합니다. `String`은 참조 타입입니다.

## 직접 해보기

합계를 음수로 바꿔 정수 나눗셈이 어느 방향으로 소수 부분을 버리는지 확인하세요. 형 변환을 나눗셈 뒤에 하면 어떻게 될까요?
