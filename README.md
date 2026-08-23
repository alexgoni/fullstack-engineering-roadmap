# Full-stack Engineering Roadmap

Java와 Spring Boot를 중심으로 Backend, Database, Test, Infrastructure 역량을 단계적으로 학습하는 장기 학습 저장소입니다.

최종 목표는 Frontend부터 Backend와 배포까지 Web Application의 전체 흐름을 직접 설계하고 구현할 수 있는 **Full-stack Engineer / Web Engineer**로 성장하는 것입니다.

## Goals

- Java와 Spring Boot로 비즈니스 규칙을 구현하고 REST API를 설계한다.
- SQL과 Database 설계를 이해한 상태에서 JPA를 사용한다.
- Frontend 요구사항부터 Database Query까지 전체 데이터 흐름을 설명할 수 있다.
- 인증·인가, 테스트, 배포와 운영의 기본 흐름을 경험한다.
- 기술을 사용한 이유와 트레이드오프를 설명할 수 있는 엔지니어가 된다.

## Learning Principles

### Build on Existing Experience

기존 Frontend 역량을 유지하면서 학습 범위를 Backend와 Infrastructure까지 확장합니다.

### Learn by Building

강의를 순서대로 소비하는 방식보다 작은 문제를 직접 해결하며 학습합니다.

```text
문제 정의
→ 필요한 개념 학습
→ 설계와 구현
→ 테스트
→ 문제 분석
→ 리팩터링
→ 회고
```

### Understand Before Abstracting

- SQL을 이해한 뒤 JPA를 사용한다.
- Cookie와 Session을 이해한 뒤 JWT를 학습한다.
- 실제 문제가 생긴 뒤 Cache나 Redis를 검토한다.
- 반복과 변경 가능성이 확인되기 전에 추상화를 추가하지 않는다.
- 기술 키워드를 늘리기 위한 도구 도입을 피한다.

## Roadmap

로드맵의 기간은 참고 기준입니다. 정해진 기간을 채우는 것보다 각 단계의 종료 조건을 만족하는 것을 우선합니다.

| Stage | Focus | Estimated Period |
|---|---|---:|
| 1 | Java와 SQL 기초 | 1~2개월 |
| 2 | Spring Boot와 REST API | 3~4개월 차 |
| 3 | PostgreSQL, JPA, QueryDSL | 4~5개월 차 |
| 4 | Next.js와 Spring Boot 통합 | 6~8개월 차 |
| 5 | 인증·인가와 Web Security | 8~9개월 차 |
| 6 | 테스트 전략 | 9~10개월 차 |
| 7 | Docker, CI/CD, 배포 | 11~12개월 차 |
| 8 | 성능, 동시성, 운영 개선 | 13~15개월 차 |

### Stage 1 — Java and SQL

Spring 코드를 이해하고 작성하는 데 필요한 Java와, Database를 직접 다루기 위한 SQL을 학습합니다.

주요 주제:

- class, interface, enum, record
- generic, collection, stream
- exception, Optional, annotation
- composition, JVM과 GC 기본
- SELECT, INSERT, UPDATE, DELETE
- JOIN, GROUP BY, ORDER BY
- PK, FK, Unique Constraint
- Transaction과 Index 기본

종료 조건:

- Java로 작은 도메인 규칙을 구현할 수 있다.
- TypeScript와 Java의 타입 및 객체 모델 차이를 설명할 수 있다.
- 여러 테이블을 설계하고 JOIN Query를 작성할 수 있다.
- Transaction과 Index가 필요한 이유를 설명할 수 있다.

### Stage 2 — Spring Boot and REST API

요청이 들어와 비즈니스 규칙이 실행되고 응답으로 변환되는 흐름을 학습합니다.

주요 주제:

- IoC와 Dependency Injection
- Controller, Application Service, Repository
- DTO와 Entity의 책임
- Validation과 Exception Handling
- HTTP Status와 REST API 설계
- Transaction Boundary

종료 조건:

- API를 직접 설계하고 구현할 수 있다.
- 각 Layer의 책임과 분리 이유를 설명할 수 있다.
- 입력 오류와 비즈니스 규칙 위반을 구분할 수 있다.
- 일관된 오류 응답을 설계할 수 있다.

### Stage 3 — Database, JPA and QueryDSL

SQL과 Database 동작을 기반으로 JPA의 추상화를 이해합니다.

주요 주제:

- Database Modeling과 Normalization
- Persistence Context와 Dirty Checking
- Lazy / Eager Loading
- 연관관계와 Transaction
- N+1 문제
- Pagination과 Dynamic Query
- QueryDSL
- Query Plan과 Index 설계

종료 조건:

- JPA 코드가 실행할 SQL을 대략 예측할 수 있다.
- N+1 문제를 재현하고 해결할 수 있다.
- 검색, 필터링, 정렬, Pagination을 구현할 수 있다.
- Query와 Index를 함께 분석할 수 있다.

### Stage 4 — Full-stack Integration

Next.js, Spring Boot, PostgreSQL을 연결해 하나의 Web Application을 구성합니다.

```text
User Interaction
→ Next.js
→ React Query
→ REST API
→ Spring Boot
→ JPA / SQL
→ PostgreSQL
```

주요 주제:

- REST API와 Response DTO
- React Query Cache
- Search Params와 Backend Filtering
- Sorting과 Pagination
- Mutation과 Cache Invalidation
- Frontend 요구사항과 Database Query의 연결

### Stage 5 — Authentication and Authorization

인증 코드를 복사하기보다 Browser와 Server 사이의 보안 흐름을 이해합니다.

학습 순서:

1. Session과 Cookie
2. Authentication과 Authorization
3. Spring Security
4. Access Token과 Refresh Token
5. Token Rotation
6. Role과 Permission
7. OAuth2

함께 다룰 주제:

- 401과 403
- CORS와 CSRF
- XSS
- 비밀번호 저장
- Cookie 보안 속성
- 리소스 소유권과 권한 검증

### Stage 6 — Testing Strategy

단순한 코드 실행 확인보다 비즈니스 규칙과 시스템 경계를 보호하는 테스트를 작성합니다.

- JUnit
- Mockito
- Domain Unit Test
- Repository Test
- Controller Test
- Integration Test
- Testcontainers

테스트 대상 예시:

- 중복된 식별 정보로 생성 요청 시 실패한다.
- 권한 없는 사용자는 다른 사용자의 리소스를 수정할 수 없다.
- 허용되지 않은 상태 전환은 실패한다.
- 작업 중 오류가 발생하면 Transaction이 Rollback된다.

### Stage 7 — Docker and Deployment

작성한 Application이 실제 운영 환경에서 어떻게 실행되는지 학습합니다.

- Docker와 Docker Compose
- Application과 Database Container 구성
- Linux 기본
- 환경변수와 Secret 관리
- Database Migration
- GitHub Actions 기반 CI/CD
- Build, Test, Image, Deploy 흐름
- 운영 로그와 Health Check

### Stage 8 — Performance and Concurrency

기능이 동작한 이후 측정 가능한 문제를 바탕으로 개선합니다.

- Query와 Index 최적화
- Optimistic / Pessimistic Lock
- Transaction Isolation
- Cache 전략
- Redis
- Rate Limiting
- Connection Pool
- Monitoring 기본

```text
측정
→ 병목 확인
→ 원인 분석
→ 개선
→ 재측정
```

## Definition of Done

다음 질문에 대부분 답할 수 있고 서비스를 직접 배포할 수 있을 때 Full-stack 또는 Web Engineer 포지션으로 성장하였다고 판단합니다.

- Spring의 DI가 왜 필요한가?
- Controller, Service, Repository의 책임은 무엇인가?
- Transaction은 왜 필요한가?
- JPA Persistence Context는 무엇인가?
- N+1 문제는 왜 발생하는가?
- Index는 언제 사용해야 하는가?
- JOIN Query를 직접 작성할 수 있는가?
- 인증과 인가의 차이를 설명할 수 있는가?
- 401과 403의 차이는 무엇인가?
- CORS와 CSRF의 차이는 무엇인가?
- Optimistic Lock과 Pessimistic Lock의 차이는 무엇인가?
- Docker로 Application과 Database를 구성할 수 있는가?
- API를 직접 설계할 수 있는가?
- 해당 API를 React Query에서 어떻게 관리할 것인가?
- Frontend 요구사항부터 Database Query까지 전체 흐름을 설명할 수 있는가?
