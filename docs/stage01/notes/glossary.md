# Glossary

## 개발 환경과 기본 타입

- Java: 프로그래밍 언어.
- JDK: Java 개발 도구 묶음.
- JVM: Java 바이트코드를 실행하는 가상 머신.
- JRE: Java 프로그램 실행 환경.
- javac: Java compiler. `.java` 파일을 `.class` 파일로 변환한다.
- java: 컴파일된 Java 프로그램을 실행하는 명령.
- bytecode: JVM이 실행할 수 있는 중간 형태의 코드.
- IDE: 코드를 작성, 실행, 디버깅하기 쉽게 도와주는 개발 도구.
- jar: 여러 `.class` 파일과 리소스를 하나의 `.jar` 파일로 묶는 도구.
- javadoc: Java 코드 주석을 기반으로 API 문서를 만드는 도구.
- jshell: Java 코드를 한 줄씩 실행하며 실험할 수 있는 대화형 도구.
- Standard Library: Java가 기본으로 제공하는 클래스와 기능 묶음. 예: `String`, `List`, `Map`, `LocalDate`.
- primitive type: Java가 객체가 아닌 값 자체로 다루는 기본 타입. `byte`, `short`, `int`, `long`, `float`, `double`, `char`, `boolean`.
- reference type: 객체의 위치를 참조하는 타입. class, interface, array, enum, record 등이 여기에 속한다.
- launcher: 프로그램 실행을 시작하는 도구. Java에서는 `java` 명령이 JVM을 띄우고 지정한 class의 `main` 메서드를 실행한다.
- runtime: 프로그램이 실제로 실행되는 환경이나 실행 시점.

## 클래스와 선언

- modifier: class, field, method, constructor 선언의 성격을 바꾸는 키워드. 예: `public`, `private`, `static`, `final`.
- return type: method가 실행을 마친 뒤 돌려주는 값의 타입. 돌려주는 값이 없으면 `void`를 사용한다.
- parameter: method나 constructor가 호출될 때 받는 값의 선언. 예: `String[] args`.
- constructor: 객체를 만들 때 실행되는 특별한 선언. class 이름과 같고 return type이 없다.
- compilation unit: Java 컴파일의 기본 단위. 보통 하나의 `.java` 파일을 의미하며, `package`, `import`, top-level type 선언으로 구성된다.

## 열거형과 컬렉션

- enum: 정해진 선택지 중 하나를 표현하는 타입 선언. 예: `BookStatus`.
- enum constant: enum 타입 안에 미리 선언된 고정 값. 예: `BookStatus.AVAILABLE`.
- switch: 하나의 값을 기준으로 여러 `case` 중 하나로 분기하는 문법.
- generic: 타입을 parameter처럼 받아서 사용하는 문법. 예: `List<String>`.
- diamond operator: generic 객체 생성 시 오른쪽 타입 인자를 생략하고 `<>`로 타입 추론을 맡기는 문법. 예: `new ArrayList<>()`.
- raw type: generic 타입 인자를 쓰지 않은 오래된 형태. 예: `new ArrayList()`.
- interface: class가 구현해야 할 기능의 약속을 표현하는 타입.
- implementation: interface의 약속을 실제 코드로 구현한 class.
- wrapper class: primitive 값을 객체처럼 다루기 위한 class. 예: `int`의 wrapper는 `Integer`.
- autoboxing: primitive 값이 wrapper 객체로 자동 변환되는 것.
- unboxing: wrapper 객체가 primitive 값으로 자동 변환되는 것.
- Iterable: 값을 하나씩 꺼내 순회할 수 있음을 나타내는 interface.
- Iterator: 순회 중 다음 값이 있는지 확인하고 다음 값을 꺼내는 객체.
- toString: 객체를 문자열로 표현할 때 호출되는 method.
