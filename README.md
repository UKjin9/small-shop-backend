# Small Shop · 회원 API

Java 21, Maven, Spring Boot, MyBatis, PostgreSQL을 사용합니다.

1. 빈 PostgreSQL 데이터베이스에서 `sql/schema.sql`을 한 번 실행합니다.
2. 환경 변수 `SPRING_DATASOURCE_URL`(JDBC URL), `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`를 설정합니다.
3. `mvn spring-boot:run`으로 실행합니다.

POST 요청에는 `X-Requested-With: small-shop` 헤더를 포함합니다. 로그인 후 발급된 세션 쿠키를 이후 요청에 함께 보냅니다.

| 요청 | 용도 |
| --- | --- |
| POST /api/signup | loginId, password, name, email, role(BUYER 또는 SELLER)로 회원가입 |
| POST /api/login | loginId, password로 로그인 |
| GET /api/session | 현재 로그인 정보 조회 |
| POST /api/logout | 세션 종료 |
