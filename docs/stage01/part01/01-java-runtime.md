# Java 실행 환경

같은 Java 프로그램을 macOS에서 개발하고 Linux 서버에서 실행할 수 있습니다. 두 환경에서 같은 파일을 쓸 수 있는 이유는 Java가 컴파일과 실행을 나누고, 운영체제마다 그 환경에 맞는 JVM을 제공하기 때문입니다.

## 소스 코드에서 실행까지

개발 도구 모음인 JDK에는 컴파일러 `javac`와 실행 도구 `java`가 들어 있습니다. 두 도구는 서로 다른 일을 합니다.

1. `javac`는 `.java` 파일의 문법과 타입을 검사하고 JVM이 이해하는 명령어인 바이트코드를 `.class` 파일에 기록합니다.
2. `java`는 JVM을 시작하고 지정한 클래스의 `main` 메서드를 호출합니다. JVM은 해당 환경에서 바이트코드를 실행합니다.

예를 들어 `java demo.Main`을 실행하면 클래스 경로(classpath)에서 `demo` 패키지의 `Main` 클래스를 찾습니다. 컴파일에 성공해도 클래스 경로가 잘못되면 프로그램을 시작할 수 없습니다.

## 실행 예제

```java
class Main {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }
}
```

실행 결과

```text
Hello, Java!
```

`Main.java`를 `javac Main.java`로 컴파일하면 `Main.class`가 생깁니다. 같은 디렉터리에서 `java Main`을 실행하면 `main` 안의 출력문이 실행됩니다.
