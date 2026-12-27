# TypeScript vs Java

학습하면서 TypeScript와 Java의 차이를 누적합니다.

## 실행과 타입

| Topic       | TypeScript                                                             | Java                                                               |
| ----------- | ---------------------------------------------------------------------- | ------------------------------------------------------------------ |
| Execution   | JavaScript로 변환된 뒤 브라우저나 Node.js에서 실행된다.                | `.java`가 `.class`로 컴파일된 뒤 JVM에서 실행된다.                 |
| Type check  | 주로 컴파일 단계에서 타입을 검사하고 런타임에는 JavaScript가 실행된다. | 컴파일 단계의 타입 검사와 JVM 런타임 모델이 함께 동작한다.         |
| Entry point | 프로젝트나 런타임 설정에 따라 시작점이 달라질 수 있다.                 | 기본적으로 `public static void main(String[] args)`에서 시작한다.  |
| Equality    | `===`를 주로 사용한다.                                                 | primitive 비교는 `==`, 객체 값 비교는 보통 `.equals()`를 사용한다. |

## 실습 중 자주 만나는 차이

| 주제                              | TypeScript                                       | Java                                               |
| --------------------------------- | ------------------------------------------------ | -------------------------------------------------- |
| [정수 나눗셈](../part01/02-types-and-operators.md) | `5 / 2`는 `2.5`                                  | `5 / 2`는 `2`, `5.0 / 2`는 `2.5`                   |
| [배열](../part01/06-arrays-and-loops.md)        | `names.push(value)`로 추가                       | 배열의 길이는 고정, 가변 목록에는 `ArrayList` 사용 |
| [조건](../part01/07-conditions.md)        | `if (name)`으로 빈 문자열 등 검사                | 문자열 자체를 조건으로 사용할 수 없음              |
| [null](../part01/08-arrays-and-null.md)        | `strictNullChecks`에서는 `string \| null`로 명시 | `String` 등 참조 타입에 `null` 할당 가능           |
| [상태](../part01/09-enums.md)        | 문자열 리터럴 유니온 또는 enum                   | enum 상수끼리 `==`로 비교                          |
| [목록](../part01/10-lists-and-generics.md)        | `names[0]`, `names.length`                       | List에서 `names.get(0)`, `names.size()`            |
