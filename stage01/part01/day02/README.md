# Day 02 - Variables, Types, and Operators

Day 02의 목표는 Java의 변수 선언, 타입 규칙, 기본 연산자를 직접 실행하며 익히는 것입니다.

## Learning Goals

- 변수 선언과 초기화의 차이를 이해한다.
- Java primitive type 8개를 다시 확인한다.
- primitive type과 reference type의 차이를 구분한다.
- 산술, 비교, 논리 연산자를 사용한다.
- 자동 타입 변환과 명시적 타입 변환의 차이를 이해한다.

## Concepts

### Variable Declaration

Java 변수는 타입을 먼저 쓰고 이름을 뒤에 씁니다.

```java
int age = 30;
String name = "Java";
```

```text
int age;
```

위 코드는 변수를 선언한 것입니다.

```text
age = 30;
```

위 코드는 값을 할당한 것입니다.

```text
int age = 30;
```

위 코드는 선언과 초기화를 함께 한 것입니다.

### Primitive and Reference Types

Java primitive type은 값 자체를 담습니다.

```java
int count = 10;
boolean active = true;
```

Reference type은 객체의 위치를 참조합니다.

```java
String name = "Java";
```

`String`은 자주 쓰이지만 primitive type이 아니라 class입니다.

### Operators

자주 쓰는 연산자는 세 묶음으로 먼저 봅니다.

| Group | Operators | Example |
|---|---|---|
| Arithmetic | `+`, `-`, `*`, `/`, `%` | `10 % 3` |
| Comparison | `==`, `!=`, `>`, `<`, `>=`, `<=` | `age >= 20` |
| Logical | `&&`, `||`, `!` | `active && verified` |

정수끼리 나누면 결과도 정수입니다.

```java
int first = 10;
int second = 3;

System.out.println(first / second); // 3
```

`int / int`의 결과는 `int`이므로 소수점 아래 값은 버려집니다. 소수점 결과가 필요하면 계산 전에 하나 이상의 값을 `double`로 바꿔야 합니다.

```java
double result = (double) first / second; // 3.333...
```

### Type Conversion

작은 범위의 값을 큰 범위 타입에 넣는 것은 자동으로 가능합니다.

```java
int count = 10;
long biggerCount = count;
double decimalCount = count;
```

큰 범위의 값을 작은 범위 타입에 넣을 때는 명시적 변환이 필요합니다.

```java
double price = 10.9;
int roundedDown = (int) price;
```

이 경우 소수점 아래 값은 버려집니다.

## Exercises

### 1. VariableBasics

변수 선언, 할당, 초기화를 확인합니다.

```powershell
cd D:\workspace\fullstack-engineering-roadmap
javac stage01\part01\day02\VariableBasics.java
java stage01.part01.day02.VariableBasics
```

### 2. PrimitiveTypes

Java primitive type 8개를 직접 출력합니다.

```powershell
cd D:\workspace\fullstack-engineering-roadmap
javac stage01\part01\day02\PrimitiveTypes.java
java stage01.part01.day02.PrimitiveTypes
```

### 3. OperatorPractice

산술, 비교, 논리 연산자를 확인합니다.

```powershell
cd D:\workspace\fullstack-engineering-roadmap
javac stage01\part01\day02\OperatorPractice.java
java stage01.part01.day02.OperatorPractice
```

### 4. TypeCastingPractice

자동 타입 변환과 명시적 타입 변환을 확인합니다.

```powershell
cd D:\workspace\fullstack-engineering-roadmap
javac stage01\part01\day02\TypeCastingPractice.java
java stage01.part01.day02.TypeCastingPractice
```

## Checklist

- [x] 변수 선언과 초기화의 차이를 설명할 수 있다.
- [x] Java primitive type 8개를 말할 수 있다.
- [x] `String`이 primitive type이 아니라 reference type임을 이해했다.
- [x] 산술, 비교, 논리 연산자를 직접 사용했다.
- [x] 자동 타입 변환과 명시적 타입 변환의 차이를 설명할 수 있다.

## Questions

- Java에서 변수 타입을 먼저 정하는 방식은 TypeScript와 어떻게 다를까?
- `int count = 3.5;`는 왜 컴파일되지 않을까?
- `double`을 `int`로 바꾸면 어떤 정보가 사라질까?
