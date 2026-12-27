# Java 실행 환경

JDK에는 Java 소스를 컴파일하는 `javac`와 프로그램을 실행하는 `java`가 들어 있습니다. 소스 파일이 프로그램으로 실행되는 과정은 다음과 같습니다.

`소스 파일(.java)` → `javac` → `바이트코드(.class)` → JVM에서 실행

예를 들어 [Book Rental의 Main.java](../../../projects/bookrental/Main.java)는 `projects.bookrental` 패키지에 속합니다. `java`는 클래스 경로(classpath)에서 `projects.bookrental.Main`을 찾아 JVM에서 `main`을 호출합니다.

## 실행 예제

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

`new String("java")`를 두 번 실행하면 내용이 같은 객체 두 개가 생깁니다. `==`는 두 변수가 같은 객체를 가리키는지 검사하므로 `false`, `String.equals()`는 문자열의 내용을 비교하므로 `true`를 반환합니다.

## 직접 해보기

두 번째 변수가 첫 번째 변수와 같은 객체를 가리키게 바꿔 보세요. 두 비교 중 어느 결과가 달라질까요?
