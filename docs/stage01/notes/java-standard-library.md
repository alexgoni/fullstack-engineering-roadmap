# Java 표준 라이브러리

**Java 표준 라이브러리**는 Java 플랫폼이 기본으로 제공하는 클래스와 인터페이스 등의 모음입니다. 날짜 계산, 문자열 처리, 목록 관리처럼 여러 프로그램에서 공통으로 필요한 기능을 담고 있습니다. JDK가 있으면 별도의 의존성을 추가하지 않고 사용할 수 있습니다.

## 언어 문법과 표준 라이브러리

`List<String> names = new ArrayList<>();` 한 줄에는 Java 문법과 표준 라이브러리가 함께 쓰입니다.

- `new`와 타입 인수를 생략하는 다이아몬드 연산자 `<>`는 Java 문법입니다.
- `List`와 `ArrayList`는 표준 라이브러리가 제공하는 인터페이스와 구현 클래스입니다.
- `String`도 표준 라이브러리에 속하는 클래스입니다.

TypeScript에서 `for...of`는 문법이고 `Map`은 JavaScript가 기본으로 제공하는 객체인 것과 비슷합니다.

## 기능별 주요 패키지

관련 있는 타입은 패키지로 묶여 있습니다. 필요한 작업에서 출발하면 어떤 패키지를 살펴볼지 좁힐 수 있습니다.

| 작업 | 패키지 | 대표 타입 |
| --- | --- | --- |
| 문자열 처리, 수학 계산, 콘솔 출력 | `java.lang` | `String`, `Math`, `System` |
| 목록 관리, 중복 제거, 키로 값 찾기 | `java.util` | `List`, `ArrayList`, `Set`, `Map` |
| 날짜 계산, 시각과 시간 간격 표현 | `java.time` | `LocalDate`, `Instant`, `Duration` |
| 파일 경로 표현, 파일 읽기와 쓰기 | `java.nio.file` | `Path`, `Files` |
| 정규 표현식으로 문자열 검색 | `java.util.regex` | `Pattern`, `Matcher` |
| HTTP 요청과 응답 처리 | `java.net.http` | `HttpClient`, `HttpRequest`, `HttpResponse` |

## 패키지와 import

`String`의 전체 이름은 `java.lang.String`입니다. Java는 `java.lang`의 공개 타입을 자동으로 가져오므로 평소에는 `String`이라고만 씁니다. 다른 패키지의 `LocalDate`도 `import java.time.LocalDate;`를 선언하면 짧은 이름으로 쓸 수 있습니다.

`import`는 소스 코드에서 짧은 이름이 어떤 타입을 가리키는지 정합니다. 라이브러리를 설치하는 기능은 없습니다. 외부 라이브러리도 같은 방식으로 가져오지만, 먼저 Maven이나 Gradle 등으로 프로젝트에 의존성을 추가해야 합니다.
