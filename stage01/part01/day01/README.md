# Day 01 - Java, JDK, IntelliJ, Execution Flow

Day 01의 목표는 Java 문법을 많이 외우는 것이 아니라, Java 코드가 어떤 도구를 거쳐 실행되는지 이해하고 직접 실행해 보는 것입니다.

## Learning Goals

- Java, JDK, JVM, JRE의 역할을 구분한다.
- IntelliJ IDEA가 Java 개발에서 어떤 일을 도와주는지 이해한다.
- `.java` 파일과 `.class` 파일의 차이를 설명한다.
- `main` 메서드에서 프로그램이 시작된다는 것을 이해한다.
- `==`와 `.equals()`의 차이를 가볍게 확인한다.

## Concepts

### Java

Java는 프로그래밍 언어입니다. 사람이 읽고 작성할 수 있는 `.java` 파일을 만들고, 이 파일은 컴파일을 거쳐 JVM이 실행할 수 있는 바이트코드가 됩니다.

### JDK

JDK는 Java Development Kit의 줄임말입니다. Java 개발에 필요한 도구 묶음입니다.

포함되는 대표 도구:

- `javac`: `.java` 파일을 `.class` 파일로 컴파일한다.
- `java`: 컴파일된 Java 프로그램을 실행한다.
- Java 표준 라이브러리

JDK 안에는 개발과 실행에 필요한 요소가 함께 들어 있습니다.

| Element | Role |
|---|---|
| `javac` | Java compiler. `.java` 파일을 `.class` 파일로 변환한다. |
| `java` | Java launcher. JVM을 실행하고 지정한 class의 `main` 메서드를 시작한다. |
| JVM | Java bytecode를 실제로 실행하는 가상 머신이다. |
| Standard Library | `String`, `List`, `Map`, `LocalDate` 같은 기본 제공 클래스 묶음이다. |
| `jar` | 여러 `.class` 파일과 리소스를 하나의 `.jar` 파일로 묶는다. |
| `javadoc` | 코드 주석을 기반으로 API 문서를 만든다. |
| `jshell` | Java 코드를 한 줄씩 실험할 수 있는 대화형 도구다. |

### JVM

JVM은 Java Virtual Machine의 줄임말입니다. `.class` 파일에 들어 있는 바이트코드를 실제로 실행합니다.

### JRE

JRE는 Java Runtime Environment의 줄임말입니다. Java 프로그램 실행에 필요한 환경입니다. 처음 학습할 때는 JDK를 설치하면 개발과 실행에 필요한 것이 함께 준비된다고 이해해도 충분합니다.

### Primitive Types

Java의 primitive type은 8개입니다.

| Category | Type | Size | Example | Description |
|---|---:|---:|---|---|
| Integer | `byte` | 1 byte | `byte level = 1;` | 아주 작은 정수 |
| Integer | `short` | 2 bytes | `short count = 100;` | 작은 정수 |
| Integer | `int` | 4 bytes | `int age = 30;` | 기본 정수 타입 |
| Integer | `long` | 8 bytes | `long views = 3_000_000_000L;` | 큰 정수 |
| Floating point | `float` | 4 bytes | `float rate = 3.14F;` | 단정밀도 실수 |
| Floating point | `double` | 8 bytes | `double temp = 36.5;` | 기본 실수 타입 |
| Character | `char` | 2 bytes | `char grade = 'A';` | 문자 하나 |
| Boolean | `boolean` | JVM dependent | `boolean active = true;` | `true` 또는 `false` |

Java 숫자 타입은 크게 정수 타입과 실수 타입으로 나눕니다.

```text
정수: byte, short, int, long
실수: float, double
```

일반적으로 정수는 `int`, 큰 정수는 `long`, 실수는 `double`을 먼저 사용합니다.

`String`은 primitive type이 아닙니다. `String`은 class로 만들어진 객체 타입입니다.

### IntelliJ IDEA

IntelliJ IDEA는 Java 코드를 작성, 실행, 디버깅하기 편하게 도와주는 IDE입니다. 내부적으로 JDK를 사용해서 컴파일과 실행을 수행합니다.

즉 IntelliJ IDEA가 Java를 직접 실행하는 것이 아닙니다. IntelliJ는 프로젝트에 설정된 JDK를 사용해서 `javac`로 컴파일하고, `java` 명령으로 JVM을 실행하는 과정을 편하게 대신 수행합니다.

IntelliJ에서 폴더를 열면 보통 로컬 설정 파일이 생길 수 있습니다.

| File or Directory | Meaning |
|---|---|
| `.idea/` | IntelliJ 프로젝트 설정 폴더 |
| `*.iml` | IntelliJ module 설정 파일 |
| `out/` | IntelliJ가 만든 컴파일 결과물 폴더 |

이 파일들은 개인 개발 환경에 따라 달라질 수 있으므로 학습 저장소에서는 보통 Git에 올리지 않습니다.

### main Method

Java Application은 보통 `main` 메서드에서 시작합니다.

```java
public static void main(String[] args) {
    System.out.println("Hello, Java!");
}
```

`java HelloJava`를 실행하면 JVM은 `HelloJava` 클래스 안에서 위 형태의 `main` 메서드를 찾아 프로그램을 시작합니다.

## Execution Flow

```text
HelloJava.java
-> javac HelloJava.java
-> HelloJava.class
-> java HelloJava
-> program output
```

## Exercises

### 0. Environment Check

먼저 터미널에서 Java 실행 도구가 연결되어 있는지 확인합니다.

```powershell
java -version
javac -version
```

두 명령 중 하나라도 실행되지 않으면 JDK가 설치되어 있지 않거나, 설치되어 있어도 터미널의 PATH에 연결되지 않은 상태입니다.

#### If `java` Is Not Recognized

PowerShell에서 아래와 같은 메시지가 나오면 현재 터미널이 Java 실행 파일을 찾지 못하는 상태입니다.

```text
'java' 용어가 cmdlet, 함수, 스크립트 파일 또는 실행할 수 있는 프로그램 이름으로 인식되지 않습니다.
```

가능한 원인:

- JDK가 아직 설치되어 있지 않다.
- JDK는 설치되어 있지만 `PATH` 환경 변수에 연결되어 있지 않다.
- IntelliJ에는 JDK가 설정되어 있지만, Windows 터미널에는 연결되어 있지 않다.

처음 학습할 때는 다음 순서를 추천합니다.

1. JDK 21 같은 LTS 버전의 JDK를 설치한다.
2. 새 PowerShell을 열고 `java -version`을 다시 확인한다.
3. `javac -version`도 함께 확인한다.
4. IntelliJ에서 Project SDK가 같은 JDK를 바라보는지 확인한다.

### 1. HelloJava

`main` 메서드와 출력문을 확인합니다.

```powershell
cd D:\workspace\fullstack-engineering-roadmap
javac stage01\part01\day01\HelloJava.java
java stage01.part01.day01.HelloJava
```

### 2. TypeComparison

Java의 기본 타입과 참조 타입을 확인합니다.

```powershell
cd D:\workspace\fullstack-engineering-roadmap
javac stage01\part01\day01\TypeComparison.java
java stage01.part01.day01.TypeComparison
```

### 3. EqualityCheck

`==`와 `.equals()`의 차이를 확인합니다.

```powershell
cd D:\workspace\fullstack-engineering-roadmap
javac stage01\part01\day01\EqualityCheck.java
java stage01.part01.day01.EqualityCheck
```

## Checklist

- [x] 터미널에서 `java -version`을 실행해 Java Runtime을 확인했다.
- [x] 터미널에서 `javac -version`을 실행해 Java Compiler를 확인했다.
- [x] `HelloJava.java`를 컴파일하고 실행했다.
- [x] `TypeComparison.java`를 컴파일하고 실행했다.
- [x] `EqualityCheck.java`를 컴파일하고 실행했다.
- [x] JDK와 JVM의 차이를 말로 설명할 수 있다.
- [x] IntelliJ IDEA가 직접 Java를 실행하는 것이 아니라 JDK를 사용한다는 것을 이해했다.
- [x] `.java`와 `.class` 파일의 차이를 설명할 수 있다.
- [x] `main` 메서드가 프로그램의 시작점임을 이해했다.
- [x] `==`와 `.equals()`의 차이를 예제로 확인했다.
- [x] Java primitive type 8개를 확인했다.
- [x] IntelliJ가 생성하는 로컬 설정 파일의 역할을 이해했다.

## Questions

- TypeScript는 보통 브라우저나 Node.js에서 실행되는데, Java는 어떤 실행 환경을 거칠까?
- Java에서 `String` 비교에 `==`를 쓰면 왜 위험할까?
- IntelliJ 없이도 Java 파일을 실행할 수 있다는 점은 왜 중요할까?
