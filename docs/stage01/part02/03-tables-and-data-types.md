# 테이블, 컬럼과 데이터 타입

테이블의 한 행은 하나의 대상을 나타내고, 각 컬럼은 그 대상의 속성을 담습니다. 상품 테이블에서 한 행은 상품 하나에 해당합니다. 모든 상품에 같은 컬럼 정의가 적용되므로 어떤 프로그램에서 상품을 등록하든 PostgreSQL은 같은 기준으로 값을 검사합니다.

## 컬럼과 데이터 타입

데이터 타입은 컬럼에 저장할 수 있는 값의 범위와 그 값에 적용할 수 있는 연산을 결정합니다. 같은 숫자라도 재고 수량에는 정수가 필요하고, 가격에는 소수점 아래까지 정확하게 계산할 수 있는 십진수가 필요합니다.

| PostgreSQL 타입 | 표현하는 값 |
| --- | --- |
| `SMALLINT`, `INTEGER`, `BIGINT` | 각각 2바이트, 4바이트, 8바이트 범위의 정수 |
| `NUMERIC(p, s)` | 전체 자릿수와 소수 자릿수를 지정한 십진수 |
| `REAL`, `DOUBLE PRECISION` | 근삿값으로 표현하는 부동소수점 수 |
| `VARCHAR(n)`, `TEXT` | 최대 길이를 n자로 정한 문자열과 길이 제한을 따로 지정하지 않은 문자열 |
| `BOOLEAN` | 참 또는 거짓 |
| `DATE`, `TIMESTAMP` | 날짜와 시간대 정보가 없는 날짜·시각 |
| `UUID` | 128비트 식별자 |

`NUMERIC(5, 2)`는 전체 다섯 자리 중 두 자리를 소수부에 사용하므로 정수부에는 최대 세 자리가 남습니다. PostgreSQL은 먼저 소수점 아래 두 자리까지 반올림한 뒤 정수부가 범위에 들어오는지 확인합니다.

| 입력값 | 반올림 결과 | 저장 여부 |
| ---: | ---: | --- |
| `12.345` | `12.35` | 저장 가능 |
| `1234.5` | `1234.50` | 정수부 네 자리로 범위 초과 |
| `999.999` | `1000.00` | 반올림으로 정수부가 네 자리가 되어 범위 초과 |

## 테이블 생성

`CREATE TABLE`은 테이블 이름과 컬럼 구성을 정의합니다. 괄호 안에서 컬럼 이름과 타입은 공백으로, 각 컬럼 정의는 쉼표로 구분합니다.

```sql
CREATE TABLE products (
    id UUID,
    name VARCHAR(100),
    price NUMERIC(10, 2),
    stock INTEGER,
    available BOOLEAN,
    created_at TIMESTAMP
);
```

생성 직후 `SELECT * FROM products;`를 실행하면 여섯 개의 컬럼과 0개의 행이 결과로 나옵니다. `*`는 모든 컬럼을 뜻합니다. 테이블 구조를 정의해도 행은 자동으로 생기지 않습니다.

**데이터 타입과 제약 조건은 역할이 다릅니다.** `id UUID`로 선언하면 PostgreSQL은 UUID 형식에 맞지 않는 입력을 거부합니다. 하지만 위 정의에서는 같은 UUID를 여러 행에 저장할 수 있고, 값이 없음을 나타내는 `NULL`도 허용합니다. 행마다 고유한 값이 필요하면 기본 키로 지정하고, 값을 생략했을 때 UUID를 자동 생성하려면 기본값을 별도로 설정합니다.

## 테이블 구조 변경

`ALTER TABLE`은 기존 테이블의 구조를 변경합니다. 다음은 상품 설명 컬럼을 추가한 뒤 이름과 타입을 차례로 바꾸고 마지막에 해당 컬럼을 삭제하는 과정입니다.

```sql
ALTER TABLE products ADD COLUMN description TEXT;
ALTER TABLE products RENAME COLUMN description TO details;
ALTER TABLE products ALTER COLUMN details TYPE VARCHAR(500);
ALTER TABLE products DROP COLUMN details;
```

이처럼 데이터베이스의 구조를 정의하고 변경하는 SQL 명령을 **데이터 정의어(DDL, Data Definition Language)**라고 합니다.
