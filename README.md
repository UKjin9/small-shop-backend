# Small Shop · 회원 API

Java 21, Spring Boot 3.5.16, MyBatis, PostgreSQL을 사용합니다. [Gradle 전환 이슈 #3](https://github.com/UKjin9/small-shop-backend/issues/3)에서 빌드 환경 변경 범위를 확인할 수 있습니다.

## 빌드

JDK 21을 설치하고 저장소 루트에서 Gradle Wrapper를 실행합니다. Gradle은 별도로 설치할 필요가 없습니다. 처음 실행할 때는 배포 파일과 의존성을 내려받을 인터넷 연결이 필요합니다.

| 작업 | Windows PowerShell | macOS / Linux |
| --- | --- | --- |
| 빌드 | `.\gradlew.bat clean build` | `./gradlew clean build` |
| 실행 | `.\gradlew.bat bootRun` | `./gradlew bootRun` |

실행 JAR은 `build/libs/`에 생성됩니다. IntelliJ IDEA에서는 이 폴더가 아닌 `settings.gradle`이 있는 프로젝트 루트를 열고 Gradle Wrapper와 JDK 21을 선택합니다.

## 실행 준비

1. 빈 PostgreSQL 데이터베이스에서 `sql/schema.sql`을 한 번 실행합니다.
2. 환경 변수 `SPRING_DATASOURCE_URL`(JDBC URL), `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`를 설정합니다.
3. 위 표의 실행 명령으로 서버를 시작합니다.

## 회원 API

POST 요청에는 `X-Requested-With: small-shop` 헤더를 포함합니다. 로그인 후 발급된 세션 쿠키를 이후 요청에 함께 보냅니다.

| 요청 | 용도 |
| --- | --- |
| POST /api/signup | loginId, password, name, email, role(BUYER 또는 SELLER)로 회원가입 |
| POST /api/login | loginId, password로 로그인 |
| GET /api/session | 현재 로그인 정보 조회 |
| POST /api/logout | 세션 종료 |
