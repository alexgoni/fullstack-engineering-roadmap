# Java 실행 환경

## Java 프로그램을 실행하면 어떤 일이 일어날까요?

JDK는 컴파일러와 실행 도구를 포함합니다. 소스 파일을 컴파일하면 JVM이 바이트코드를 실행합니다. Java 25는 버전, Temurin은 배포판, LTS는 장기 지원을 뜻합니다.

### 실행 예제

```java
System.out.println("Hello, Java!");

String first = new String("java");
String second = new String("java");
System.out.println(first == second);
System.out.println(first.equals(second));
```

실행 결과

```text
Hello, Java!
false
true
```

두 번의 `new`가 서로 다른 문자열 객체를 만듭니다. `==`는 두 참조가 같은 객체를 가리키는지, `String.equals()`는 글자가 같은지 검사합니다. TypeScript에서 문자열 원시값을 `===`로 비교할 때와 다른 점입니다.

### 실행 경로 읽기

- `projects/bookrental/Main.java`의 패키지는 `projects.bookrental`이고 클래스 이름은 `Main`입니다. 실행할 때는 전체 이름인 `projects.bookrental.Main`을 사용합니다.
- `javac`는 소스 코드를 `.class`로 컴파일합니다.
- `java`는 클래스 경로(classpath)에서 해당 클래스를 찾아 JVM에서 `main`을 실행합니다.

## 직접 해보기

두 번째 변수가 첫 번째 변수와 같은 객체를 가리키게 바꿔 보세요. 두 비교 중 어느 결과가 달라질까요?
