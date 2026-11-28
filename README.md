# IndieGo

공연장을 찾는 밴드, 공연을 찾는 관객 모두를 위한 플랫폼

국내 인디 밴드씬을 위한 공연 예약 서비스.
SNS에서 흩어져 있던 공연장 섭외 · 라인업 구성 · 관객 모집을
공연 생성 → 밴드 모집·라인업 확정 → 예매 → 취소표 대기열의 한 흐름으로 통합

> 현재: 설계·스키마 완료, 서비스 레이어 구현 중

## 주요 기능

| 사용자 | 기능 |
|---|---|
| 공연장 운영자 | 공연장·공연 등록, 밴드 모집, 지원 수락/거절, 라인업 확정, 예매 오픈 |
| 밴드 | 밴드 프로필, 모집 중인 공연 지원 |
| 관객 | 공연 탐색, 예매·취소, 매진 시 취소표 대기 |

## 핵심 과제: 예매 및 대기열 동시성

- 잔여 좌석은 예매할 때와 대기자에게 취소표를 넘길 때만 줄어들고, 결제 시간 초과·예매 취소·대기자 미응답 시 다시 복구
- 취소표가 나오면 대기 1순위 몫으로 좌석을 먼저 잡아 둔 뒤 제안 → 일반 예매와 좌석이 겹치는 이 순간에 락 적용 (낙관적/비관적 락 비교 예정)
- 코드 검증과 별개로 DB 제약 조건으로도 좌석 초과·중복 대기를 한 번 더 차단

## 기술 스택

Java 17 · Spring Boot 4 · Spring Data JPA (Hibernate 7) · PostgreSQL 18 · Flyway · Gradle

도입 예정: Spring Security (카카오·구글 로그인), Redis

## 실행

```sql
-- PostgreSQL (postgres 계정)
CREATE USER indiego WITH PASSWORD '비밀번호';
CREATE DATABASE indiego OWNER indiego;
```

```properties
# 프로젝트 루트 .env
DB_PASSWORD=비밀번호
```

```bash
# Windows
.\gradlew bootRun
# macOS / Linux
./gradlew bootRun
```

스키마는 Flyway가 `db/migration`의 SQL로 자동 생성.

## 설계

- 기획서: [docs/overview.md](docs/overview.md)
- ERD: [dbdiagram](https://dbdiagram.io/d/IndieBand-69ec050fddb9320fdc480774)