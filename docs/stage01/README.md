# Stage 01 — Java와 SQL 기초

Java로 도서 대여 같은 작은 업무 규칙을 표현하고, SQL로 관련 데이터를 저장하고 조회하는 단계입니다.

## Part 01 — Java 기초

**15번 Book Rental v1**까지 마쳐 Part 01을 완료했습니다. 다음은 **Part 02 — SQL 기초**입니다.

| 순서                                        | 학습 주제                | 복습 질문                                        |
| ------------------------------------------- | ------------------------ | ------------------------------------------------ |
| [01](part01/01-java-runtime.md)             | JDK, JVM과 프로그램 실행 | JDK와 JVM은 각각 언제 쓰일까?                    |
| [02](part01/02-types-and-operators.md)      | 변수, 타입 변환과 연산자 | 왜 double 변수에 담아도 소수점이 사라질까?       |
| [03](part01/03-classes-and-constructors.md) | 클래스, 생성자와 패키지  | 한 클래스로 만든 두 객체는 무엇이 다를까?        |
| [04](part01/04-encapsulation.md)            | 메서드와 캡슐화          | 잘못된 대여 요청은 어디서 막을까?                |
| [05](part01/05-static-and-final.md)         | `static`과 `final`       | 각 객체의 값과 공유하는 값을 어떻게 구분할까?    |
| [06](part01/06-arrays-and-loops.md)         | 배열과 반복문            | 인덱스가 꼭 필요한 반복은 언제일까?              |
| [07](part01/07-conditions.md)               | 조건문과 논리 연산자     | 조건의 순서를 바꾸면 결과가 달라질까?            |
| [08](part01/08-arrays-and-null.md)          | 배열의 기본값과 `null`   | 빈 배열과 null 참조는 어떻게 다를까?             |
| [09](part01/09-enums.md)                    | `enum`과 도서 상태       | 분실 상태를 추가하면 무엇이 달라질까?            |
| [10](part01/10-lists-and-generics.md)       | `List`와 컬렉션          | 값 삭제와 인덱스 삭제는 어떻게 구분할까?         |
| [11](part01/11-object-arrays-and-lists.md)   | 객체 배열과 객체 리스트  | 같은 객체를 두 목록에 넣고 변경하면 어떻게 될까? |
| [12](part01/12-exceptions.md)               | 오류와 예외 처리         | 예외를 어디서 잡고 언제 호출자에게 넘길까?       |
| [13](part01/13-interfaces.md)              | 인터페이스               | 구현을 바꿔도 유지할 동작은 무엇일까?            |
| [14](part01/14-records.md)                 | record                   | 값을 표현하는 데 어떤 정보가 필요할까?           |
| [15](../../projects/bookrental/README.md)   | Book Rental v1           | 도서 대여 규칙을 어떻게 검증할까?                |

## Part 02 — SQL 기초

**03번 테이블, 컬럼과 데이터 타입**까지 마쳤습니다. 다음은 **04번 기본 키와 제약 조건**입니다.

테이블의 기본 키와 외래 키를 정하고, SELECT와 JOIN으로 여러 테이블을 조회합니다. 데이터 변경과 트랜잭션을 연습하고 인덱스가 조회에 미치는 영향을 살펴봅니다.

학습 문서는 [part02/](part02/)에, 독립적인 SQL 실습은 [playground/sql/](../../playground/sql/)에 모읍니다.

| 순서 | 학습 주제 |
| --- | --- |
| [01](part02/01-databases-and-sql.md) | 데이터베이스, RDBMS와 SQL |
| [02](part02/02-postgresql-setup.md) | PostgreSQL 설치와 개발 환경 구성 |
| [03](part02/03-tables-and-data-types.md) | 테이블, 컬럼과 데이터 타입 |
| 04 | 기본 키와 제약 조건 |
| 05 | 데이터 추가와 조회 (`INSERT`, `SELECT`) |
| 06 | 조건 검색 (`WHERE`와 조건 연산자) |
| 07 | 데이터 수정과 삭제 (`UPDATE`, `DELETE`) |
| 08 | 정렬과 페이지 나누기 (`ORDER BY`, `LIMIT`, `OFFSET`) |
| 09 | 외래 키와 테이블 관계 |
| 10 | 여러 테이블 조회 (`JOIN`) |
| 11 | 집계 함수, `GROUP BY`와 `HAVING` |
| 12 | 서브쿼리 |
| 13 | 트랜잭션과 ACID |
| 14 | 인덱스와 실행 계획 |
| 15 | Book Rental v2 — 데이터베이스 설계 |

## Stage 완료 기준

- Java 소스가 컴파일되고 실행되는 흐름을 설명할 수 있다.
- TypeScript와 Java의 타입 및 객체 모델을 비교할 수 있다.
- Java로 작은 도메인의 규칙을 구현하고 잘못된 입력과 상태를 검증할 수 있다.
- 관련 테이블을 설계하고 JOIN으로 필요한 데이터를 조회할 수 있다.
- 트랜잭션과 인덱스가 필요한 상황을 설명할 수 있다.
