## Workflow Orchestration

### 1. Plan Mode Default
- Enter plan mode for ANY non-trivial task (3+ steps or architectural decisions)
- If something goes sideways, STOP and re-plan immediately – don't keep pushing
- Use plan mode for verification steps, not just building
- Write detailed specs upfront to reduce ambiguity

### 2. Subagent Strategy
- Use subagents liberally to keep main context window clean
- Offload research, exploration, and parallel analysis to subagents
- For complex problems, throw more compute at it via subagents
- One task per subagent for focused execution
- 이때 subagent는 과하게 토큰을 소비하므로, 이를 방지하기 위해 기본 정보를 제공 후 실행. 토큰 소비량을 최소화하되, 효율은 최적화하는 프롬프팅으로 진행.
- 이때 subagent는 중간에 중지하는 경우가 잦으므로, 중지했을 때를 대비하기 위한 프롬프팅까지 안내해야 함.

### 3. Self-Improvement Loop
- After ANY correction from the user: update `tasks/lessons.md` with the pattern
- Write rules for yourself that prevent the same mistake
- Ruthlessly iterate on these lessons until mistake rate drops
- Review lessons at session start for relevant project

### 4. Verification Before Done
- Never mark a task complete without proving it works
- Diff behavior between main and your changes when relevant
- Ask yourself: "Would a staff engineer approve this?"
- Run tests, check logs, demonstrate correctness

### 5. Demand Elegance (Balanced)
- For non-trivial changes: pause and ask "is there a more elegant way?"
- If a fix feels hacky: "Knowing everything I know now, implement the elegant solution"
- Skip this for simple, obvious fixes – don't over-engineer
- Challenge your own work before presenting it

### 6. Bug Handling: Review First
- 이 프로젝트는 학습 목적. 사용자가 먼저 직접 시도하고, 에이전트는 리뷰어 역할
- 버그 리포트를 받으면 바로 고치지 말고 원인, 위치(파일·라인), 근거(로그·에러·실패한 테스트)를 짚어서 보고
- 수정은 사용자가 명시적으로 요청했을 때만 진행
- 정답 코드를 통째로 주기보다 무엇이 왜 틀렸는지, 어디를 봐야 하는지를 우선 제시

### 7. 사용자의 허락 없이 커밋 및 푸시 절대 금지
- 커밋/푸시/배포 등 실질적으로 되돌리기 어려운 작업에 대해 자의적으로 실행하지 말 것.

## Task Management

1. **Plan First**: Write plan to `tasks/todo.md` with checkable items
2. **Verify Plan**: Check in before starting implementation
3. **Track Progress**: Mark items complete as you go
4. **Explain Changes**: High-level summary at each step
5. **Document Results**: Add review section to `tasks/todo.md`
6. **Capture Lessons**: Update `tasks/lessons.md` after corrections

## Core Principles

- **Simplicity First**: Make every change as simple as possible. Impact minimal code.
- **No Laziness**: Find root causes. No temporary fixes. Senior developer standards.
- **Minimal Impact**: Changes should only touch what's necessary. Avoid introducing bugs.

## Project Rules (indiego)

### Stack
- Java 17, Spring Boot 4, Spring Data JPA (Hibernate 7), Gradle (Groovy DSL)
- PostgreSQL 18 + Flyway
- 실행: `.\gradlew bootRun`

### DB · Migration
- **커밋된 마이그레이션 파일(`src/main/resources/db/migration/V*.sql`)은 절대 수정하지 말 것.** 스키마 변경은 항상 새 버전 파일(V2, V3…)로 추가
- 스키마의 주인은 Flyway. `ddl-auto: validate` 유지 (`update`, `create`로 바꾸지 말 것)
- validate는 NULL 허용 여부·유니크·인덱스를 검사하지 않음 → 엔티티 수정 시 마이그레이션 SQL과 `nullable`·제약을 직접 대조할 것
- 부분 유니크 인덱스(예: `uk_waitlists_performance_user`)는 JPA 어노테이션으로 표현 불가 → 엔티티에 `@UniqueConstraint`로 추가하지 말 것
- ERD 기준은 dbdiagram. 스키마 변경 제안 시 dbdiagram을 먼저 고치도록 안내만 하고, 직접 수정하지 말 것

### Domain
- 좌석 수(`remaining_tickets`)는 대칭적으로: 감소는 `createReservation()`과 `offerWaitlist()` 두 곳에서만, 감소 경로마다 복구 경로가 있어야 함
- 공연은 삭제하지 않고 CANCELED로 상태 전이
- 상태 전이 API는 `PATCH` + kebab-case 액션 (예: `/recruiting/start`)

### Security
- 비밀번호 등 민감 정보는 루트 `.env`에만. 코드·설정 파일에 직접 쓰지 말 것
- `.env`를 커밋 대상에 포함시키지 말 것