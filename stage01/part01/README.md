# Part 01 - Java Development Basics

Part 01은 Java 개발 환경, 실행 흐름, 타입, 객체 모델의 기본 감각을 잡는 학습 묶음입니다.

이 Part는 7일 안에 끝내는 고정 일정이 아닙니다. 필요한 개념을 충분히 다루고, 질문이 생기면 해당 내용을 흡수하면서 진행합니다.

## Part Goals

- Java, JDK, JVM, IntelliJ IDEA의 역할을 구분한다.
- `.java` 파일이 `.class` 파일로 컴파일되고 실행되는 흐름을 이해한다.
- 기본 타입과 참조 타입의 차이를 익힌다.
- package, classpath, source root의 기본 감각을 익힌다.
- class, constructor, field, method, encapsulation의 역할을 이해한다.
- static, final, 배열, 반복문을 통해 Java 기본 문법의 뼈대를 잡는다.
- Book Rental 도메인 v1을 구현할 준비를 한다.

## Curriculum

순서는 학습 흐름에 따라 조정할 수 있습니다.

| Step | Topic | Output |
|---|---|---|
| Day 01 | Java, JDK, IntelliJ, 실행 흐름 | HelloJava, TypeComparison, EqualityCheck |
| Day 02 | 변수, 타입, 연산자 | 기본 타입과 참조 타입 예제 |
| Day 03 | class, constructor, package, classpath | Book, BookDemo |
| Day 04 | method와 encapsulation | Book 대여/반납 규칙 |
| Day 05 | static과 final | Counter, StaticDemo |
| Day 06 | 배열과 반복문 | ArrayTypingDrill, ArrayDemo, ForEachDemo |
| Day 07 | 조건문과 분기 | ConditionQuizDrill, GradeDemo, LoginAccessDemo |
| Day 08 | 배열 심화와 `null` | ArrayDefaultValueDemo, NullArrayDemo |
| Day 09 | enum | BookStatus, EnumDrill, EnumDemo, BookWithStatus, BookStatusDemo |
| Day 10 | List와 컬렉션 | ListDrill, ListDemo, Book, BookStatus, BookListDemo |
| Day 11 | 객체 배열과 객체 리스트 | Book Rental 도메인 확장 |
| Day 12 | interface | 역할과 구현 분리 |
| Day 13 | record | 값을 담는 간단한 객체 |
| Day 14 | Mini project | Book Rental v1 |

## Practice Rule

사용자가 특정 개념을 직접 타이핑하며 익히고 싶다고 요청하면, 타이핑용 `Drill` 파일을 추가합니다.

타이핑용 파일은 처음부터 정답을 모두 채워두지 않고, 사용자가 단계별로 직접 작성할 수 있는 최소 뼈대만 둡니다. 별도의 완성 예제는 꼭 필요할 때만 추가합니다.

## Notes

- [Java Declaration Syntax](../notes/java-declaration-syntax.md)

## Retrospective Questions

- Java에서 `main` 메서드는 왜 필요한가?
- TypeScript의 `type`/`interface`와 Java의 `class`/`interface`는 어떻게 다른가?
- 객체의 상태를 직접 바꾸지 않고 메서드로 바꾸는 이유는 무엇인가?
- static field를 많이 쓰면 어떤 문제가 생길 수 있는가?
- 배열과 List는 어떤 차이가 있는가?
- `boolean`보다 `enum`이 더 적합한 상황은 언제인가?
