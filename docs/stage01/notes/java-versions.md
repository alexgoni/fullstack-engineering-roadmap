# Java 버전과 JDK 배포판

**Java 버전**은 사용할 수 있는 언어 기능과 표준 API의 범위를 정합니다. **JDK 배포판**은 특정 버전의 Java 개발 도구를 기업이나 커뮤니티가 빌드해 제공하는 제품입니다. 예를 들어 Eclipse Temurin 25에서 배포판은 Eclipse Temurin이고 Java 버전은 25입니다.

## Java SE와 OpenJDK

```text
Java SE (Java 플랫폼 표준 명세)
    │
    └── OpenJDK (Java SE를 구현하는 오픈소스 프로젝트)
            │
            ├── Oracle JDK                 (Oracle)
            ├── Oracle OpenJDK             (Oracle)
            ├── Eclipse Temurin            (Eclipse Adoptium)
            ├── Amazon Corretto            (Amazon)
            ├── Microsoft Build of OpenJDK (Microsoft)
            ├── Azul Zulu                  (Azul)
            └── Red Hat build of OpenJDK   (Red Hat)
```

- **Java SE**는 Java 언어, 가상 머신, 표준 라이브러리가 따라야 하는 규칙을 정의합니다.
- **OpenJDK**는 이 규칙에 따라 컴파일러, JVM, 표준 라이브러리 등을 개발하는 오픈소스 프로젝트입니다.
- **JDK 배포판**은 OpenJDK 코드를 운영체제와 CPU에 맞춰 빌드하고 테스트한 결과물입니다.

Temurin 25와 Corretto 25는 배포사가 달라도 같은 Java SE 25 표준을 따릅니다. 반면 Temurin 21에서 Temurin 25로 올리면 같은 배포판에서 더 새로운 문법과 API를 사용할 수 있습니다.

## Java 버전과 장기 지원

Java는 일반적으로 6개월마다 새 기능 버전을 출시합니다. 그중 일부는 Node.js의 LTS처럼 장기간 업데이트를 받습니다. 대표적인 LTS 버전은 Java 8, 11, 17, 21, 25이며 구체적인 지원 기간은 배포사에 따라 달라집니다.

## 주요 버전별 변화

| 버전 | 정식 도입된 기능                        | 학습할 때 만나는 예                         |
| ---- | --------------------------------------- | ------------------------------------------- |
| 5    | 제네릭, enum, 향상된 for문              | `List<String>`, `for (String name : names)` |
| 7    | 다이아몬드 연산자, try-with-resources   | `new ArrayList<>()`                         |
| 8    | 람다, Stream API                        | `names.forEach(System.out::println)`        |
| 10   | 지역 변수 타입 추론                     | `var count = 3;`                            |
| 11   | 문자열 공백 검사 API                    | `title.isBlank()`                           |
| 14   | switch 표현식                           | `String message = switch (...) { ... };`    |
| 16   | record                                  | `record Point(int x, int y) {}`             |
| 17   | sealed 클래스                           | 상속 가능한 타입 제한                       |
| 21   | 가상 스레드, switch 패턴 매칭           | 값의 타입에 따른 분기                       |
| 25   | 간결한 소스 파일과 인스턴스 main 메서드 | `void main()`                               |
