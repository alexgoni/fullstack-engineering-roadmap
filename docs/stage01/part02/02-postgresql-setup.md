# PostgreSQL 설치와 개발 환경 구성

PostgreSQL은 클라이언트가 보낸 SQL을 실행하고 결과를 돌려주는 데이터베이스 서버입니다. 이번 실습에서는 Docker로 PostgreSQL 서버를 실행하고 IntelliJ의 SQL 콘솔을 클라이언트로 사용합니다. 콘솔을 닫아도 서버는 계속 실행됩니다.

## Docker로 PostgreSQL 실행하기

macOS에서는 Docker Desktop이 Linux 가상 머신 안에서 Docker Engine을 실행합니다. Docker Compose는 서버를 실행하는 데 필요한 설정을 `compose.yaml` 파일로 관리합니다.

| 구성 요소 | 실습에서의 역할 |
| --- | --- |
| 이미지(Image) | `postgres:18`에 PostgreSQL 18을 실행하는 데 필요한 프로그램과 초기화 스크립트가 들어 있습니다. |
| 컨테이너(Container) | 이미지를 바탕으로 만든 독립적인 환경에서 PostgreSQL 서버가 실행됩니다. |
| 볼륨(Volume) | 데이터베이스 파일을 컨테이너와 별도로 보관합니다. |

Docker Desktop을 실행한 뒤 저장소 루트에서 실습 디렉터리로 이동합니다. `up -d`는 [Compose 설정](../../../playground/sql/compose.yaml)에 따라 컨테이너를 백그라운드에서 실행하고, `ps`는 실행 상태와 연결된 포트를 보여 줍니다.

```sh
cd playground/sql
docker compose up -d
docker compose ps
```

처음 실행할 때 PostgreSQL 이미지의 초기화 스크립트는 `POSTGRES_USER`와 `POSTGRES_PASSWORD`로 관리자 계정을 설정하고 `POSTGRES_DB`에 지정한 데이터베이스를 만듭니다. 이미 초기화된 볼륨을 다시 연결하면 기존 데이터를 사용하므로 환경 변수만 바꿔도 계정이나 비밀번호가 갱신되지는 않습니다.

## 데이터 저장과 서버 중지

`postgres-data:/var/lib/postgresql`에서 왼쪽은 Docker가 관리하는 볼륨 이름이고 오른쪽은 컨테이너 내부의 경로입니다. PostgreSQL이 이 경로 아래에 기록한 데이터는 컨테이너를 삭제해도 같은 볼륨을 다시 연결하면 사용할 수 있습니다.

- `docker compose stop`으로 서버를 잠시 멈추고 `docker compose start`로 다시 실행합니다.
- `docker compose down`은 컨테이너와 기본 네트워크를 삭제합니다. 볼륨은 남으므로 다음에 `docker compose up -d`로 컨테이너를 다시 만들 수 있습니다.
- **`docker compose down -v`는 실습 데이터가 담긴 볼륨까지 삭제합니다.**

## 클라이언트 연결과 확인

포트 설정 `127.0.0.1:5432:5432`는 Mac의 `127.0.0.1:5432`로 들어온 연결을 컨테이너의 `5432` 포트로 전달합니다. 두 포트 번호가 다르면 클라이언트에는 Mac 쪽 포트를 입력합니다.

IntelliJ는 접속 정보를 **Data Source**로 저장하고 PostgreSQL용 JDBC 드라이버를 통해 서버와 통신합니다. 실습에서는 `127.0.0.1:5432`에 `postgres` 계정으로 접속해 `roadmap` 데이터베이스를 사용합니다.

SQL 콘솔에서 현재 연결된 데이터베이스와 사용자, 서버 버전을 한 번에 확인할 수 있습니다.

```sql
SELECT current_database(), current_user, version();
```

`SELECT`는 조회 결과에 담을 값을 지정합니다. 여기서는 서버가 현재 연결 정보를 제공하므로 테이블을 지정하는 `FROM`이 필요 없습니다. 결과는 한 행에 세 열로 표시되며, 실습 환경에서는 차례로 `roadmap`, `postgres`, PostgreSQL 18의 버전 정보가 나옵니다.
