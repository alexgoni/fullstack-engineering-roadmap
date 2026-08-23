# TypeScript vs Java

학습하면서 TypeScript와 Java의 차이를 누적합니다.

## Day 01

| Topic | TypeScript | Java |
|---|---|---|
| Execution | JavaScript로 변환된 뒤 브라우저나 Node.js에서 실행된다. | `.java`가 `.class`로 컴파일된 뒤 JVM에서 실행된다. |
| Type check | 주로 컴파일 단계에서 타입을 검사하고 런타임에는 JavaScript가 실행된다. | 컴파일 단계의 타입 검사와 JVM 런타임 모델이 함께 동작한다. |
| Entry point | 프로젝트나 런타임 설정에 따라 시작점이 달라질 수 있다. | 기본적으로 `public static void main(String[] args)`에서 시작한다. |
| Equality | `===`를 주로 사용한다. | primitive 비교는 `==`, 객체 값 비교는 보통 `.equals()`를 사용한다. |
