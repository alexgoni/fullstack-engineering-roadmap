# 변수, 타입과 연산자

Java에서는 변수 이름 앞에 타입을 씁니다. `int total = 275;`에서 `int`는 타입, `total`은 변수 이름, `275`는 초기값입니다.

| 기본 타입                      | 쓰임                  | 예시                           |
| ------------------------------ | --------------------- | ------------------------------ |
| `byte`, `short`, `int`, `long` | 정수                  | `long views = 3_000_000_000L;` |
| `float`, `double`              | 실수                  | `float rate = 0.5F;`           |
| `char`                         | UTF-16 코드 단위 하나 | `char grade = 'A';`            |
| `boolean`                      | 참과 거짓             | `boolean active = true;`       |

숫자 사이의 밑줄은 자릿수를 읽기 쉽게 해 줍니다. 끝의 `L`은 정수 리터럴을 `long`으로, `F`는 실수 리터럴을 `float`으로 지정합니다.

## 실행 예제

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

두 결과를 모두 `double`에 담아도 값이 다른 이유는 형 변환 시점입니다.

- `a`는 두 정수를 나눈 몫 `91`을 `91.0`으로 변환합니다.
- `b`는 `total`을 먼저 `double`로 변환해 실수 나눗셈을 합니다.
- `%`는 정수 나눗셈의 나머지인 `2`를 구합니다.

## 직접 해보기

합계를 음수로 바꿔 몫과 나머지의 부호를 확인하세요. `(double)`을 나눗셈 결과에 적용했을 때도 비교해 보세요.
