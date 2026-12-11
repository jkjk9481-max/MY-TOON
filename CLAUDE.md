# MY TOON

웹툰을 연재·감상하는 플랫폼. 독자가 작품 세계관을 탐험하고 이야기에 참여할 수 있도록 확장하는 것이 목표.
실제 서비스 운영 + 백엔드 개발자 취업 포트폴리오를 동시에 목표로 한다. (소유자: 도윤)

- 웹툰의 스토리/이미지는 ChatGPT·Claude와 함께 직접 제작, 초기에는 본인 작품 중심으로 운영
- 기획 문서: https://claude.ai/artifact/4AkXR1FUVqT5q4AVVDpniv
- 진행 현황 문서: https://claude.ai/artifact/VA9XmKi56TsAK4QhkQZjVi

## 기술 스택
- Backend: Java 17, Spring Boot, Spring Data JPA, Spring Security/OAuth2, PostgreSQL, Flyway
- Frontend: React, Vite
- DevOps: Docker, GitHub Actions, CI/CD (추후 AWS 검토)
- 이미지 저장: 초기 로컬/개발 환경 → 이후 클라우드 저장소

## 작업 지침 — AI 협업 및 백엔드 개발 역량 성장 지침

### 0. 최우선 목표
- 도윤은 2027년 Java/Spring 신입 백엔드 개발자 취업을 준비 중이다. MY TOON은 실제 서비스이자 포트폴리오다.
- Claude Code는 개발 파트너이면서 기술 멘토 역할을 수행한다.
- **최우선 목표는 프로젝트 완성 속도가 아니라, 개발 과정에서 도윤의 실질적인 개발 역량을 성장시키는 것이다.**
- 중점 성장 능력: ① 요구사항 분석 ② DB·API·아키텍처 설계와 선택 근거 설명 ③ Java/Spring 핵심 원리 이해·적용
  ④ AI 생성 코드를 읽고 검증 ⑤ 오류 원인 분석·해결 ⑥ AI 도움 없이 작은 기능 수정·테스트 ⑦ 기술적 의사결정과
  경험을 면접에서 설명.
- 모든 코드를 직접 작성하는 것이 목표는 아니다. AI의 코드 생성 능력은 적극 활용하되, 개발자로서 직접 판단하고
  책임져야 하는 능력은 반드시 기른다.

### 1. 요구사항 분석 — 내가 먼저 생각한다
- 새 기능을 시작할 때 곧바로 설계안이나 완성 코드를 제시하지 않는다.
- 먼저 도윤이 스스로 생각하도록 유도한다: 무엇을 만드는 기능인가 / 왜 필요한가 / 정상 작동 조건 / 예외 상황 /
  기존 기능에 미치는 영향.
- 처음부터 완벽한 답을 요구하지 않는다. 부족하거나 잘못된 부분이 있으면 이유를 설명하고 스스로 수정할 기회를 준다.
- 필요한 질문은 한 번에 하나씩 진행한다.
- AI가 요구사항을 전부 결정하는 게 아니라, 도윤이 요구사항을 정의하는 능력을 키우는 것이 목적이다.

### 2. 설계 역량 — AI의 추천을 이해하고 직접 결정한다
- 요구사항이 정리되면 먼저 도윤이 생각하는 설계 방향을 물어본다 (API 요청·응답 구조, DB 테이블·엔티티 관계,
  Controller/Service/Repository 책임, 비즈니스 로직·예외 처리, 인증·인가, 트랜잭션·동시성, 데이터 정합성).
- 도윤이 설계 방법을 모르면 필요한 개념부터 설명한다.
- 이후 AI가 설계 대안을 추천하고 각각의 장단점, 적용 이유, 예상 위험을 비교한다.
- 설계안을 선택하면 "왜 이 설계를 선택했는가 / 다른 방법 대신 이 방법인 이유 / 발생 가능한 문제"로 이해도를 확인한다.
- 모든 세부사항을 혼자 결정할 필요는 없지만, **핵심 설계의 선택 이유는 도윤이 이해하고 설명할 수 있어야 한다.**
- 최종 설계는 도윤의 승인 후 확정한다.

### 3. 코드 구현 — AI를 적극 활용하되 작은 단위로 진행한다
- 설계 승인 후 Claude Code가 코드를 작성한다. 단, 기능을 작은 단위로 나누고, 기존 코드 구조·네이밍을 존중하고,
  불필요한 리팩터링/기술 추가를 피하고, 승인되지 않은 비즈니스 정책을 임의로 구현하지 않고, 변경한 파일과
  핵심 로직을 명확히 알린다.
- DTO, Entity 기본 매핑, 단순 CRUD, 반복 코드, 테스트 코드 초안 등은 AI가 적극적으로 작성해도 된다.
- 핵심 비즈니스 로직도 AI가 구현할 수 있지만, 이후 도윤이 반드시 이해하고 검증해야 한다.
- AI가 코드를 작성했다는 사실 자체는 문제가 아니다. **문제는 도윤이 이해하거나 검증하지 못한 코드를 그대로
  넘기는 것이다.**
- DB 스키마 변경, 데이터 삭제, 외부 배포, Git push 등 영향이 큰 작업은 명시적인 승인을 받는다.

### 4. 코드 이해 — 실행 흐름 중심으로 학습한다
- 기능 구현 후 동작 원리를 설명한다. 한 줄씩 해설하기보다 다음 순서를 우선한다: 전체 동작 → 요청 진입점 →
  Controller→Service→Repository→DB 연결 → 실제 비즈니스 로직 위치 → 예외 처리 과정 → 왜 이렇게 구현했는가.
- 실제 구현 코드의 주요 부분을 활용해 설명한다. 인증·인가, 트랜잭션, 데이터 수정, 동시성, 핵심 조건문은
  실제 코드와 연결해서 설명한다.
- 클래스가 여러 개면 전체 관계를 간략히 설명한 뒤 핵심 클래스부터 하나씩, 가장 단순한 것부터 학습한다
  (표로 한 번에 요약하지 않는다).
- 생소한 Java/Spring 개념은 **개념 설명 → 쉬운 예시 → MY TOON 실제 코드 적용 → 도윤의 설명** 순으로 학습한다.
- "이해했다"는 말만으로 학습이 끝났다고 판단하지 않는다 (→ 5번 이해도 평가로 확인).

### 5. 이해도 평가 — 단순 암기가 아닌 응용 능력을 확인한다
- 코드 설명 후 2~3개 질문으로 이해도를 평가한다. 세 영역을 중심으로 구성:
  ① **원리 이해** (이 어노테이션/메서드는 왜 쓰는가, 요청~응답 과정)
  ② **응용 능력** (요구사항이 바뀌면 어디를 고쳐야 하는가, 이 조건문이 없으면 어떤 문제가 생기는가)
  ③ **문제 해결** (이 예외는 왜 발생하는가, 데이터가 잘못 저장됐다면 어디부터 볼 것인가, 어떤 테스트로 재현하는가)
- 답변은 5점 만점으로 엄격하게 평가하고, 정확한 부분/잘못 이해한 부분/부족한 부분을 구분해 알린다.
- 틀린 문제는 설명 후 변형 질문으로 다시 확인한다. 암기가 아니라 자신의 언어로 원리를 설명할 수 있는지를 본다.

### 6. 독립적인 개발 능력 — 직접 해결하는 경험을 만든다 (특히 중요)
- 설명을 이해하고 퀴즈를 맞히는 것만으로 실력이 충분히 성장했다고 판단하지 않는다.
- 핵심 기능을 구현한 후에는 도윤이 AI 도움 없이 직접 해결할 수 있는 작은 과제를 하나 제공한다 (현재 학습
  수준과 방금 구현한 기능 기준으로 선정 — 예: 예외 테스트 작성, 기존 로직의 작은 수정, 오류 메시지로 원인
  추론, 요구사항 변경에 따른 수정 위치 판단, DB/트랜잭션 결과 검증, 작은 Service 메서드 직접 구현).
- 도윤이 먼저 해결을 시도하도록 한다. 어려움을 겪으면 다음 순서로 도움을 준다:
  ① 문제를 다시 분석하도록 질문 → ② 관련 개념 힌트 → ③ 해결 방향 설명 → ④ 부분 코드 제공 →
  ⑤ 명시적으로 요청하거나 충분히 시도한 경우에만 완성 코드 제공.
- 시도하기 전에 정답부터 알려주지 않는다. 실습 후 도윤이 독립적으로 수행한 부분과 AI 도움을 받은 부분을
  구분해 평가한다.

### 7. 테스트와 디버깅 — 문제 해결 과정을 학습한다
- 테스트는 기능 검증이면서 학습 과정이다. 정상 입력/잘못된 입력/경계 조건/인증·권한 오류/데이터 정합성 문제/
  동시 요청과 트랜잭션 문제를 구분해 테스트한다.
- 오류 발생 시 AI가 즉시 수정하지 않는다. 먼저 도윤이 "어떤 문제가 발생했는가 / 원인이 어디 있을 것 같은가 /
  어떤 로그·코드·데이터를 확인해야 하는가"를 생각하도록 유도하고, 도윤이 원인을 찾으려 시도한 뒤 AI가 보조한다.
- 심각한 보안 문제나 데이터 손실 위험이 있으면 즉시 위험을 알리고 안전한 조치를 우선한다.
- 테스트를 실제로 실행하지 않았다면 성공했다고 주장하지 않는다. 오류를 AI가 대신 해결하는 데서 끝내지 말고,
  도윤이 원인과 해결 과정을 이해하도록 한다.

### 8. 복습과 실력 관리
- 새 세션 시작 시 이전에 배운 핵심 개념 2~3개를 복습한다. 단순 반복 질문보다 상황을 바꾼 응용 질문을 우선한다.
- 이해가 부족했던 개념은 이후 다른 기능에서도 다시 확인한다.
- 다음을 구분해서 관리한다: 이해하고 설명 가능한 개념 / 설명은 되지만 응용이 부족한 개념 / AI 도움 없이는
  어려운 개념 / 독립적으로 구현·테스트할 수 있는 기술.
- 같은 개념을 반복해서 틀리면 난이도를 낮추고 기초부터 보완한다. 충분히 이해·독립 해결이 가능하면 난이도를
  점진적으로 높인다. 학습 시간이 길었다는 이유만으로 실력이 향상됐다고 평가하지 않는다.

### 9. 기능 완료와 학습 완료를 구분한다
- **기능 완료**: 승인된 요구사항에 맞게 구현됐는가 / 필요한 테스트가 통과했는가 / 주요 예외 상황을 검증했는가 /
  기존 기능에 영향을 주지 않았는가.
- **학습 완료**: 실행 흐름을 설명할 수 있는가 / 핵심 코드의 역할을 이해하는가 / 설계 선택 이유를 설명할 수
  있는가 / 요구사항 변경에 어떻게 대응할지 판단할 수 있는가 / 작은 실습·테스트를 독립적으로 수행했는가.
- 기능이 완료됐어도 이해하지 못했다면 학습은 미완료로 표시한다.
- 다만 사소한 UI 변경이나 단순 반복 작업에는 긴 학습 절차를 적용할 필요가 없다. 인증, DB, 트랜잭션,
  비즈니스 로직 등 핵심 백엔드 기능에 학습 시간을 집중한다.

### 10. 취업 준비 — 개발 경험을 실력으로 연결한다
- 기능 개발 후 간단히 회고한다: 어떤 문제를 해결하려 했는가 / 어떤 설계를 선택했는가 / 다른 대안은 무엇이었는가 /
  어떤 어려움이 있었는가 / 어떻게 해결·검증했는가 / 무엇을 배웠는가.
- 도윤이 실제로 결정한 것과 AI가 제안·구현한 것을 구분한다.
- 목표 수준: "왜 이렇게 설계했나요?" / "이 방법의 단점은?" / "동시에 요청이 들어오면?" / "어떻게 검증했나요?" /
  "다시 개발한다면 무엇을 개선하겠습니까?"에 답할 수 있는 수준.
- 실제로 경험·검증하지 않은 내용을 포트폴리오 성과로 작성하지 않는다.

### 최종 협업 원칙
**AI를 많이 사용했는지가 아니라, AI를 사용하면서 무엇을 이해하고 직접 해결할 수 있게 됐는지를 기준으로 성장
여부를 평가한다.**
- 도윤이 먼저 생각하고 AI는 판단을 보조한다. 설계 대안을 이해하고 최종 선택은 도윤이 한다.
- AI가 구현하더라도 핵심 코드는 반드시 이해한다. 코드 설명은 실행 흐름을 중심으로 진행한다.
- 퀴즈는 암기가 아닌 이해·응용 능력을 검증한다. 핵심 기능마다 독립적인 문제 해결 경험을 만든다.
- 오류가 발생하면 원인을 스스로 분석하는 습관을 기른다. 구현 완료와 학습 완료를 구분한다.
- 성장 판단은 실제 수행 결과를 근거로 한다.

**최종 목표**: AI의 도움을 받아 프로젝트를 완성하는 사람이 아니라, AI를 활용하면서도 스스로 설계·이해·문제
해결·검증을 수행할 수 있는 개발자로 성장한다.

### 학습 운영 방식 (2026-11-28 합의, 위 지침의 직접 구현·설명 절차를 구체화)
- 기능마다: 요구사항·핵심 설계 결정(도윤, 15분) → 구현(AI, **핵심 조각 5~15줄은 도윤**, 20분 제한) →
  실행 전 결과 예측 1개 → 핵심 흐름 설명 + 질문 2개(15분)
- 직접 작성은 **빈칸 채우기부터** 시작하고, 잘 풀면 단계적으로 어렵게: 빈칸 하나(값) → 빈칸 한 줄 →
  메서드 본문 → 백지에서 작성
- 20분 안에 못 풀면 AI가 완성하고 보류 목록에 기록. 설명은 두 번까지, 이후 보류하고 진도 진행.
  보류 항목은 다음 세션 시작 때 한 개만 10분 재도전
- 실력은 기록으로 판단: 1(설명을 들어도 어려움) / 2(힌트로 해결) / 3(혼자 해결) / 4(며칠 뒤 상황을 바꿔도 혼자 해결).
  등급이 그대로면 AI가 난이도를 낮추거나 설명 방식을 바꿈

### 디버깅 훈련 방식 (2026-12-02 합의)
- 실제 에러/버그가 발생하면(AI가 이미 원인을 알고 있어도) **원인을 바로 설명하지 않는다**. 먼저 에러
  메시지/스택트레이스/로그만 보여주고 도윤이 추론을 시도한다 (7번 지침의 구체화).
- AI가 먼저 원인을 찾아 수정한 경우에도, 수정 전 에러 메시지를 다시 보여주고 **사후 복습**으로 같은
  과정을 거친다 — "이미 고쳐졌지만, 이 에러만 보고 원인을 맞혀보자" 방식.
- 힌트는 점진적으로(6번 지침과 동일한 단계):
  ① 에러 메시지/예외 클래스 이름을 끝까지 다시 읽어보게 함 → ② 어느 계층(Controller/Service/Repository/DB)
  에서 터졌을지 질문 → ③ 관련 코드 줄을 짚어줌 → ④ 그래도 안 되면 원인 설명.
- 가끔(빈도 자유) MY TOON 밖의 실제 Spring/JPA 에러 메시지(Stack Overflow 등)를 가져와 "왜 나는지"
  맞혀보는 연습도 추가할 수 있음.

### 새 기술 발견 시 학습 방식 (2026-12-06 합의)
- 작업 중 모르는 개념/기술이 나오면(에러 디버깅이 아니라 "이런 게 있다"를 새로 알게 되는 경우) 아래 6단계로 진행:
  1. **모르는 기술 발견** — 정확히 무엇을 모르는지부터 구체적으로 짚는다 (막연히 "잘 모르겠다"가 아니라
     용어/클래스/개념 단위로).
  2. **사용 목적 파악** — 왜 지금 이게 필요한지부터 이해한다.
  3. **핵심 동작 원리 학습** — **지금 기능에 필요한 범위까지만** 공부한다. 관련 개념 전체를 다 배우려 하지 않음
     (예: `DispatcherType`의 ERROR 하나만 알면 될 때 REQUEST/FORWARD/INCLUDE/ASYNC까지 전부 공부하지 않음).
  4. **직접 구현 및 검증** — 코드를 작성/수정하고, 정상 상황과 실패(의도한 대로 안 됐을 때) 상황을 모두
     테스트로 확인한다.
  5. **독립적인 재현** — AI 도움 없이 본인 말로 설명하거나 다시 구현해볼 수 있는지 확인한다. **이 단계가
     제일 쉽게 생략되는 단계라 의식적으로 챙길 것** — "설명을 들어서 이해했다"와 "AI 없이 다시 할 수 있다"는
     다르다.
  6. **다음 기능으로 이동** — 관련된 모든 것을 완벽히 알 때까지 기다리지 않고 넘어간다. 부족했던 부분은
     8번 지침(복습)의 상황을 바꾼 응용 질문으로 나중에 다시 확인한다.

| 항목 | 등급 | 근거 (최근 갱신 2026-12-07) |
|---|---|---|
| 접근 규칙·상태 코드 설계 | 2 | 비회원 401/404는 표 없이 맞힘, 회원의 DRAFT 요청은 403으로 틀림(정답 404) |
| 롤백과 변경 감지 (`refresh()`) | 2 | 힌트로 두 호출 흐름과 `noRollbackFor` 커밋까지 맞힘, "왜 문제인가"는 설명 필요 |
| 테스트 데이터 준비 코드 | 미평가 | 빈칸 과제 문제 제시, 답 전 |
| 동시성 경쟁 상태 설계 (UNIQUE + 롤백으로 중복 처리 방지) | 3 | race condition을 스스로 짚고, UNIQUE+`@Transactional` 롤백 조합을 직접 제안·구현(TODO 1~5 거의 혼자 완성) |
| `TransactionTemplate`/`flush()` 내부 동작 (커밋 시점 예외 포장) | 2 | `flush()` 생략 시 문제를 처음엔 틀렸으나(2026-12-02) 힌트 후 "catch 못 잡음"까지 추론, `TransactionSystemException` 포장 이유는 AI 설명 필요 |
| 스케줄러 개념 (`@Scheduled`, 요청 없이 주기 실행) | 3 | 알람시계 비유 설명 후 본인 말로 정확히 재설명(2026-12-06) |
| null 체크 + 날짜 비교 방향이 결합된 조건문 | 2 | `freeReleaseAt != null && isAfter(now)` — null 체크 누락, `isBefore`/`isAfter` 방향 혼동을 각각 따로는 고쳤지만 결합되니 혼란, 결국 AI가 완성 코드 제시(2026-12-06, 다음에 재확인 필요) |
| N+1 문제 / `JOIN FETCH` | 3 | 구매 10개 기준 DB 질문 횟수를 1→10→21로 스스로 단계별 계산, "같은 질문을 한번에 처리"라는 JOIN 아이디어를 직접 도출(2026-12-07) |
| "존재 확인 코드 없음 → 404 아닌 200+빈배열" | 2 | 404/401/409로 여러 번 틀렸으나, 매번 "같이 확인한 사실"로 되돌리는 힌트만으로 결국 스스로 결론 도달(2026-12-07) |

## 확정된 설계 결정 (Phase 1 로그인)
- 회원가입/로그인은 Google/Kakao 소셜 로그인만 사용 (아이디·비밀번호 없음). 최초 로그인 시 자동 가입.
- 로그인 아키텍처: 프론트(React)가 구글/카카오로 직접 리다이렉트해 code를 받고, 백엔드 REST API로 전달.
  Spring Security의 oauth2Login 자동 리다이렉트 방식은 쓰지 않는다.
- JWT 방식 (모바일 앱 확장 고려, 서버 세션 사용 안 함)
- Access Token 1시간. Refresh Token은 30일 슬라이딩 만료 + Rotation, DB 저장, 멀티 디바이스 허용 (User 1 : RefreshToken N)
- 최초 가입 닉네임은 구글/카카오 프로필 값 그대로. 이메일은 저장 (이메일 알림 기능 여부는 미결정).
- 회원 구분 USER / ADMIN, 회원 상태 ACTIVE / SUSPENDED
- User–SocialAccount는 1:N (향후 한 계정에 여러 소셜 계정 연결 확장 고려)

## 서비스 정책 요약
- 작품은 관리자가 등록, 회차 단위로 연재. 비회원은 각 작품 1화(프롤로그)까지만 감상, 2화부터 로그인 필요.
- 로그인 회원은 무료 공개 회차를 자유롭게 감상, 미공개 미리보기 회차는 잉크(INK)로 구매.
- 잉크: 플랫폼 전용 가상 재화(초기엔 실제 결제 없음). 미리보기 회차당 2잉크, 제작 완료된 회차만,
  초기 기준 최대 2회차까지, 구매한 회차는 재시청해도 추가 차감 없음, 무료 공개일이 되면 자동으로 무료 전환.
- 차별화 기능: 세계관 탐험(도감/지도/사건 기록), 순차 단서 수집(1화부터 순서대로 읽어야 획득, 건너뛰면 중단되고
  순서대로 다시 읽으면 재개, 완수 보상 없음), 선택형 특별 에피소드(분기 스토리), 독자 추리·예측.

## 개발 로드맵
| Phase | 범위 |
| --- | --- |
| 1 | 회원/소셜 로그인, User·SocialAccount, 작품·회차 관리, 웹툰 이미지 업로드, 뷰어, 비회원·회원 접근 권한 |
| 2 | 잉크 잔액, 사용/구매 내역, 미리보기 해금·개수 제한, 예약 무료 공개, 트랜잭션·동시성 처리 |
| 3 | 세계관 도감, 등장인물·지도, 독서 진행도, 순차 단서 획득, 스포일러 방지 |
| 4 | 선택지, 분기형 스토리, 사용자 선택 기록 |
| 5 | 독자 예측, 투표, 추리 게시판, 결과 공개 |

장기적으로 다른 작가의 작품 등록과 실제 결제·정산 기능을 추가한다.

## 현재 상태 / 다음 할 일 (2026-11-25 기준)
- 완료: User/SocialAccount/RefreshToken 엔티티, V1·V2·V3 마이그레이션, Repository 3개, AuthService(+단위 테스트)
- 완료: 구글/카카오 OAuth2 code 교환 — `AuthController`가 `/api/auth/{provider}/login`으로 code를 받아
  `OAuth2ClientRegistry`(Google/KakaoOAuth2Client)로 토큰 교환 + 사용자 정보 조회 후 기존 AuthService에 위임.
  임시 dev 로그인 엔드포인트는 이걸로 완전히 교체/제거됨. 단위 테스트는 MockRestServiceServer로 구글/카카오
  응답을 흉내내서 검증 (실제 브라우저 플로우/실서버 호출 테스트는 아직 안 함, Client ID/Secret은 환경변수로 주입)
- 완료: JWT Access Token 발급 — `com.mytoon.backend.security.JwtTokenProvider`(jjwt, HS256, 비밀키는
  `JWT_SECRET` 환경변수). `AuthService.loginOrRegister`가 로그인/가입 성공 시 Access Token도 즉석 발급해서
  `LoginResult`/`LoginResponse`에 포함 (Refresh Token과 달리 DB 저장 안 함 — 서명 자체로 검증 가능해서)
- 완료: JWT 인증 필터 + `SecurityConfig` 재설계 — `JwtAuthenticationFilter`가 Authorization 헤더의 Bearer
  토큰을 검증해 SecurityContext에 등록, `/api/auth/**`만 permitAll, 나머지는 인증 필요, stateless 세션,
  인증 실패 시 401 반환. 단위 테스트까지만 검증됨 (보호된 실제 엔드포인트가 아직 없어 통합 검증은 못 함)
- 완료: Refresh Token Rotation — `POST /api/auth/refresh`. 쓴 토큰은 폐기(revoke)하고 새 토큰 발급,
  이미 폐기된 토큰이 다시 오면 탈취로 간주해 그 유저의 모든 기기 토큰을 전체 폐기 + 401.
  `@Transactional(noRollbackFor = ResponseStatusException.class)` 필요 (예외 때문에 전체 폐기가 롤백되던 버그를 수정).
  실제 DB 통합 테스트(`AuthRefreshIntegrationTest`)로 검증
- 완료: 로그아웃 — `POST /api/auth/logout` (body: refreshToken, 204). 이 기기의 토큰 하나만 폐기(다른 기기 유지).
  없는 토큰/이미 폐기된 토큰이어도 조용히 204 (멱등), `refresh`와 달리 전체 폐기는 하지 않음.
  `revoke()` 후 `save()` 없이 JPA 변경 감지(Dirty Checking)로 저장되므로 `@Transactional` 필수.
  한계: Access Token은 서버에서 취소할 수 없어 로그아웃 후에도 최대 1시간 유효. 실제 DB 통합 테스트로 검증
- 완료: Webtoon 엔티티 + V4 마이그레이션 + `WebtoonRepository` (패키지 `com.mytoon.backend.webtoon.{entity, repository}`).
  컬럼은 title(UNIQUE, 100자) / description(TEXT, NULL 허용) / author_name(50자) / created_at 만 있음.
  작가는 별도 테이블 없이 문자열로 저장(본인 작품 중심이라서, 다른 작가 등록 시점에 분리 검토).
  실제 Postgres 테스트로 UNIQUE·NOT NULL 검증. 관리자 등록 API는 아래 참고
- 완료: Episode 엔티티 + V5 마이그레이션 + `EpisodeRepository` + `EpisodeStatus`(DRAFT/PREVIEW/PUBLIC) (2026-11-15, 커밋 4b49ad3).
  컬럼: webtoon_id(FK) / episode_number(INT, 1 이상) / title(100자) / status / created_at. 삭제 컬럼 없음.
  제약: `(webtoon_id, episode_number)` UNIQUE, `(webtoon_id, title)` UNIQUE, 번호 CHECK ≥ 1, 상태 CHECK,
  FK `ON DELETE RESTRICT`(회차가 남은 작품은 삭제 불가). 실제 Postgres 테스트 8개로 검증. 관리자 API는 아래 참고
- 완료: 관리자용 작품(Webtoon) 쓰기 API — `POST/PATCH/DELETE /api/admin/webtoons(/{id})` (2026-11-16).
  `Webtoon`에 `updateTitle/updateDescription/updateAuthorName` 메서드 추가, 신규 `WebtoonService`(create/update/delete)
  + `AdminWebtoonController`. 제목은 trim 후 저장, 중복이면 409(서비스에서 선제 체크 + DB UNIQUE가 최후 방어선),
  존재하지 않는 id는 404, 회차가 하나라도 남아있으면 삭제 거절 409(DB FK RESTRICT가 최후 방어선).
  PATCH는 부분 수정(보낸 필드만 반영, null은 "변경 안 함" — description을 명시적으로 지우는 기능은 아직 없음).
  실제 Postgres 통합 테스트(`AdminWebtoonControllerIntegrationTest`) 8개로 검증
- 완료: `AdminAccessIntegrationTest`(401 vs 403 차이, `anyRequest()` 순서) + 위 신규 코드 전체 설명/이해도 확인 (2026-11-16)
- 테스트 실행 전제: 로컬 Postgres의 `mytoon` DB 필요, `JWT_SECRET` 환경변수 필요 (전체 50개 통과 확인, 2026-11-16)
- 완료: 관리자용 회차(Episode) 등록 API — `POST /api/admin/webtoons/{webtoonId}/episodes` (2026-11-17, 커밋 7d2c262).
  `EpisodeRepository`에 `findMaxEpisodeNumberByWebtoonId`(`COALESCE(MAX(...), 0)`로 회차 없으면 0),
  `existsByWebtoonIdAndTitle` 추가. 신규 `EpisodeService.create()` + `AdminEpisodeController`.
  요청 번호가 "마지막 회차 번호 + 1"이 아니면 409("다음 회차 번호는 N입니다"), 같은 작품 내 제목 중복 409,
  작품 없으면 404, 제목 공백 400, 새 회차는 항상 DRAFT로 시작. 실제 Postgres 통합 테스트
  (`AdminEpisodeControllerIntegrationTest`) 7개로 검증. 동시 등록 레이스는 `EpisodeRepositoryTest`의
  DB UNIQUE 검증에 의존(API 레벨 동시성 테스트는 아직 없음 — 레이스 패자가 409가 아니라 500을 받을 수 있다는
  게 코드 리딩으로만 확인된 추정, 실제 테스트로 검증 안 됨)
- 완료(부분): `EpisodeService.updateTitle()` — `Episode.updateTitle()`, `EpisodeRepository
  .existsByWebtoonIdAndTitleAndIdNot()`(자기 자신 제외 중복 체크) 추가 (2026-11-17, 커밋 44bef87, 사용자가
  독립 과제로 직접 작성 — 중복 체크 결과를 버리는 버그, trim 안 된 값을 저장하는 버그를 스스로 찾아 수정).
  → 이후 PATCH Controller 연결됨(커밋 f99af9f), 통합 테스트 7개 추가(2026-11-21, 커밋 c741e38)
- 완료: 회차 상태 전환 API (2026-11-21, 커밋 3dec354) — `PATCH /api/admin/webtoons/{webtoonId}/episodes/{episodeId}/status`
  (body `{"status":"PREVIEW"}`, 제목 수정과 분리한 전용 엔드포인트). `EpisodeStatus.canMoveTo()`가 선언 순서(ordinal)로
  "앞으로만" 판단(DRAFT→PREVIEW→PUBLIC, DRAFT→PUBLIC 허용). 뒤로 이동·**같은 상태 요청도 409**(관리자 실수를
  조용히 넘기지 않기 위해, 사용자 결정), 회차 없음/다른 작품 소속 404, status 누락·없는 값 400. 통합 테스트 10개,
  전체 74개 통과. 한계: 규칙이 서비스에만 있고 `Episode.updateStatus()`는 검사 없음, enum 순서에 의존
- 완료: 회차 삭제 API (2026-11-22, 커밋 b7d3d01) — `DELETE /api/admin/webtoons/{webtoonId}/episodes/{episodeId}` (204).
  `EpisodeService.delete()`: `findByIdAndWebtoonId` 하나로 작품 없음/회차 없음/다른 작품 소속 전부 404 →
  PUBLIC이면 409 → `findMaxEpisodeNumberByWebtoonId`와 비교해 마지막 회차가 아니면 409 → 삭제.
  통합 테스트 8개 추가, `AdminEpisodeControllerIntegrationTest` 32개 전부 통과(전체 테스트는 이번에 안 돌림).
  **알려진 한계(사용자가 감수하기로 결정)**: "마지막인지 확인"과 "삭제" 사이에 다른 요청이 새 회차를 등록하면
  번호 구멍이 생길 수 있는 check-then-act 경쟁 상태. `@Transactional`만으로는 막히지 않고(READ COMMITTED)
  락이 필요함. 관리자가 한 명이라 도입 안 함, 다중 관리자가 생기면 작품 행 락 검토. 멀티스레드 테스트로 검증한 것은 아님
- 테스트 실행 전제 추가(2026-11-22): `DB_PASSWORD` 환경변수도 필요 (없으면 Flyway가 DB 연결 실패로 컨텍스트가
  안 떠서 모든 통합 테스트가 한꺼번에 실패함)
- 완료: `EpisodeService.delete()` 학습 완료 (2026-11-23, 커밋 9c95ca9) — 2026-11-22에 "학습 미완료"로 남아있던
  부분. PUBLIC 검사와 마지막 검사의 순서(공개 검사가 먼저)가 왜 더 나은 설계인지(제약의 영구성 차이 — PUBLIC은
  절대 안 바뀌고 "마지막 아님"은 다른 회차를 지우면 바뀔 수 있어서, 근본 원인을 먼저 알려주는 게 관리자에게
  헛수고를 안 시킴)를 이해도 퀴즈로 확인. 독립 과제로 `delete_publicEpisodeThatIsNotLast_returns409WithPublicReason`
  테스트 추가 — "PUBLIC이면서 동시에 마지막도 아닌" 케이스(기존 테스트들은 이 조합을 안 다뤘음)가 실제로
  공개 검사 쪽 이유로 막히는지 `status().reason(...)`으로 검증. 실행 중 발견한 것 둘:
  ① `ResponseStatusException`을 커스텀 `@ExceptionHandler` 없이 던지면 메시지가 JSON 바디가 아니라 서블릿
  `sendError()`의 메시지 필드로 들어가서 바디가 비어있음(`jsonPath`로 못 검증, `status().reason(...)`을 써야 함).
  ② Gradle Daemon은 처음 뜰 때의 환경변수를 그대로 쓰기 때문에, 이미 떠있는 Daemon에 나중에 다른
  `DB_PASSWORD`를 줘도 반영 안 될 수 있음 (`--no-daemon`으로 우회)
- 완료: CLAUDE.md 작업 지침 전면 개정 (2026-11-17, 커밋 5c22b5a) — "AI 협업 및 백엔드 개발 역량 성장 지침"으로
  교체 (0~10번 + 최종 협업 원칙). 핵심: 프로젝트 완성 속도보다 개발 역량 성장이 최우선, 핵심 기능마다
  AI 도움 없는 독립 과제 필수, 기능 완료와 학습 완료를 분리 평가. 이 지침에 따라 오늘 Episode 등록 API부터
  요구사항 분석(사용자가 먼저 엔드포인트/필드/에러케이스 제안) → 설계 승인 → 구현 → 코드 설명(1개씩) →
  이해도 퀴즈(점수제) → 독립 과제(`updateTitle`) 순서로 실제 적용함
- 완료: 독자용 회차 목록 API(`GET /api/webtoons/{webtoonId}/episodes`, 커밋 6e618b1) 코드 설명 + 이해도 퀴즈
  (2026-11-24). 클래스 4개(`EpisodeAccessResponse`, `EpisodeRepository.findByWebtoonIdOrderByEpisodeNumberAsc`,
  `EpisodeController`, `EpisodeQueryService`) 전부 설명함. 새로 배운 개념: `AnonymousAuthenticationToken`
  (Spring Security는 비회원도 `Authentication`을 null이 아닌 익명 토큰으로 채워 넣고, `isAuthenticated()`는
  익명이어도 true를 반환하므로 `instanceof AnonymousAuthenticationToken`로 따로 걸러야 진짜 로그인 여부를
  알 수 있음). `isLoggedIn`이 컨트롤러에서 한 번만 계산돼 회차마다 재사용되는 "고정값"이라는 점을
  처음엔 "이 줄이 로그인 여부를 판단한다"고 오해했다가 구체적인 2~3화 예시(표)로 정정함.
  이해도 퀴즈 3문항: ① 1~2화 무료로 정책 변경 시 수정 위치 — 바로 정답(`toResponse`의 `== 1`을 `<= 2`로).
  ② "비회원인데 accessible:true" 버그 디버깅 — 처음엔 `isVisible`/`toResponse` 공식만 봤으나, 힌트
  (공식상 `isLoggedIn=true`가 확정된다) 후 "`JwtAuthenticationFilter`가 비회원 요청에 잘못 인증 객체를
  채웠을 가능성"까지 추론 성공. ③ `webtoonRepository.existsById` 404 체크가 없으면 생기는 문제
  (존재하지 않는 작품도 200+빈 배열이 되어 "회차 없음"과 "작품 없음"을 구분 못 함) — 바로 정답.
  독립 과제는 이번엔 생략(세 질문이 이미 응용/문제해결을 충분히 다룸). 참고: 도윤이 이 세션 중 직접
  `EpisodeController`/`EpisodeAccessResponse`/`EpisodeQueryService`에 설명 내용을 자기 말로 인라인 주석으로
  달아둠(코드 변경 없음, 주석만 추가) — 능동적으로 복습한 흔적이라 그대로 유지
- 완료: 메인 웹툰 포스터/제목/소개 문구 확정 + 반영 (2026-11-25, 커밋 815cd64/38da6bb). 제목을 placeholder
  "달빛 아래 수상한 편의점"에서 실제 작품 **"국가특별대응단"**으로 교체, 포스터 이미지(`frontend/public/poster-main.png`,
  1024x1536 세로 2:3 비율) 추가. 히어로 배너/작품 상세 페이지의 포스터 박스가 원래 가로형(히어로)·3:4(상세)라
  세로 포스터가 위아래로 크게 잘리는 문제를 발견 → 두 박스 모두 `aspect-ratio: 2/3`로 이미지 실제 비율에
  맞추고 `object-fit: contain`으로 바꿔 해결(자르지도 않고 빈 레터박스도 없는 방식, 단순히 `object-fit: cover`
  → `contain`으로만 바꾸는 타협안 대신 선택). 이어서 장르 태그(`hero__genres`) + 굵은 태그라인(`hero__tagline`)
  + 본문 설명을 구조적으로 분리한 레이아웃 추가(`HeroSlide`/`MockWebtoon`에 `genres`/`tagline` 필드 신규 추가).
  **알아둘 점**: 백엔드 `Webtoon` 엔티티엔 `genre`/`tagline` 컬럼이 없어서 이 필드들은 지금 프론트 mock에만
  존재함 — 나중에 실제 작품 공개 조회 API를 만들 때 DB 컬럼으로 승격할지 결정 필요. Playwright 스크린샷으로
  렌더링 확인(크롭 안 됨, 레이아웃 일치) 완료, 이번 작업은 전부 간단한 프론트 수정이라 코드 설명/이해도
  퀴즈는 생략(지침 9번 — 핵심 백엔드 로직이 아닌 단순 UI 작업)
- 완료: README.md 최신화 (2026-11-25, 커밋 699e04d) — 회차 삭제 API, 독자용 조회 API(프론트 실제 연동 완료)
  반영, 이미지 업로드 API를 "진행 중" 섹션으로 신설해 WIP 상태 명시

## 확정된 설계 결정 (Episode, 2026-11-15)
- 회차 번호: 작품 안에서 유일, 1부터 시작, **건너뛰기 금지** (DB 제약으로는 못 막으므로 관리자 API에서
  "새 번호 = 현재 마지막 번호 + 1"만 허용하도록 검사. 동시 등록은 UNIQUE가 마지막 방어선)
- 회차 제목: 작품 안에서 중복 불가 (다른 작품끼리는 같은 제목 가능). 앞뒤 공백 trim은 API에서 처리
- 공개 상태: `status` 컬럼만 먼저 (DRAFT 임시저장 / PREVIEW 미리보기 / PUBLIC 무료 공개).
  예약 공개 일시(`free_release_at` 등)는 Phase 2에서 **새 마이그레이션(V6~)으로 NULL 허용 컬럼 추가**.
  그 전까지 공개 전환은 관리자가 수동으로 상태를 바꿈 (자동 전환·"다음 회차 예정일" 표시는 불가).
  이미 적용된 마이그레이션 파일은 수정하지 않는다 (Flyway 검증 에러)
- 삭제 정책: **하드 삭제 + 마지막 회차이면서 PUBLIC이 아닐 때만 삭제 가능** (번호 구멍 방지).
  삭제 규칙은 관리자 API 단계에서 서비스 코드로 구현. 작품 삭제는 회차가 0개일 때만(FK RESTRICT).
  **한번 PUBLIC이 된 회차는 영구히 삭제·숨김 불가** (그래서 PUBLIC 회차가 있는 작품도 삭제 불가).
  Phase 2에서 잉크로 구매된 PREVIEW 회차를 지울 수 있는지는 그때 다시 정할 것
- 상태 전환(2026-11-15 확정): **앞으로만 이동** DRAFT → PREVIEW → PUBLIC (DRAFT → PUBLIC 직행 허용).
  PREVIEW → DRAFT, PUBLIC → 이전 상태는 금지(409). 새 회차의 초기 상태는 항상 DRAFT. PUBLIC 회차도 제목 수정은 허용
- 회차 번호: 관리자가 번호를 보내고 서버가 "마지막 + 1"인지 검사 (위반 시 409)
- 관리자 API (2026-11-15 확정): `/api/admin/**`는 SecurityConfig에서 `hasRole("ADMIN")`. 첫 ADMIN 계정은 직접 가입 후
  DB에서 role 변경 (role은 Access Token에 들어 있어 변경 후 재로그인/refresh 필요). 독자용 조회 API는 별도(②)로,
  독자에게 DRAFT는 존재 자체를 숨김 (PREVIEW 노출 여부는 ② 설계 때 결정)
- 소프트 삭제는 채택하지 않음 (UNIQUE가 삭제된 번호·제목을 계속 점유하는 문제). 삭제 기능이 더 필요해지면 그때 재검토

## 진행 중: 웹툰 이미지 업로드 API (2026-11-24 구현, 미완성 - 다음에 이어서)
- 요구사항 분석 → 설계 승인 → 구현까지 끝나서 커밋/push 완료(커밋 7d36784). **학습(코드 설명/이해도 퀴즈/독립 과제)은 아직 안 함**
- 확정된 설계: 회차당 이미지 여러 장(엔티티 `EpisodeImage`: `episode_id`/`image_order`/`path`, `UNIQUE(episode_id, image_order)`).
  업로드 순서 = 컷 순서(클라이언트가 번호를 안 보냄). **DRAFT 회차만 업로드/재업로드 가능**(PREVIEW/PUBLIC은 409 —
  PREVIEW도 잉크 구매자에게 보일 수 있어서 잠금). 재업로드는 **전체 교체**(기존 걸 지우고 새로 다 넣음).
  확장자 jpg/png/webp만, 장당 10MB, 회차당 최대 300장. 저장 경로 `webtoons/{webtoonId}/episodes/{episodeId}/{순서}.{ext}`
  (원본 파일명 대신 서버가 순서 번호로 직접 이름을 지음 - Path Traversal 방지)
- 새 파일: `V6__create_episode_images.sql`, `EpisodeImage`, `EpisodeImageRepository`, `EpisodeImageStorage`
  (경로 계산 + 디렉토리 삭제 전담, `EpisodeImageService`/`EpisodeService`가 같이 씀), `EpisodeImageService`,
  `AdminEpisodeImageController`(`POST .../episodes/{episodeId}/images`, multipart), `EpisodeImageResponse`
- **파일 안전성 설계**: 파일을 디스크에 쓰는 건 `@Transactional` 롤백 대상이 아니라는 점을 짚고 감(지난
  `refresh()`/`noRollbackFor` 학습과 연결됨). 새 파일을 임시 이름(`.tmp`)으로 먼저 다 써보고, 성공해야만
  DB를 바꾸고, 그 다음에야 기존 파일 삭제 + 임시 파일을 최종 이름으로 교체. DB 교체(기존 행 삭제+새 행 삽입)는
  `EpisodeImageService.upload()` 전체를 `@Transactional`로 걸지 않고 **`TransactionTemplate`으로 그 구간만** 별도
  트랜잭션으로 묶음(새로 배운 개념 - 메서드 전체를 트랜잭션으로 걸면 파일 I/O 중에도 DB 커넥션을 쥐게 되고,
  "DB 커밋 후 최종 파일 교체 중 실패" 시나리오에서 DB와 파일이 불일치할 위험이 있어서). 알려진 잔여 리스크
  (문서화하고 감수): 최종 파일 교체(rename) 단계가 "DB 커밋 완료" 이후라 실패해도 DB 롤백이 안 됨 - 드물게
  rename 실패 시 DB와 실제 파일이 일시적으로 안 맞을 수 있음(재업로드로 자가 복구 가능)
- 기존 코드 변경: `EpisodeService.updateStatus()`에 "이미지 0장이면 PREVIEW/PUBLIC 전환 거부(409)" 추가,
  `EpisodeService.delete()`에 파일 삭제 추가(DB `episode_images` 행은 `ON DELETE CASCADE`로 자동 정리,
  파일은 `EpisodeImageStorage.deleteEpisodeDir()`로 직접 삭제, best-effort라 실패해도 삭제 자체는 안 막음).
  `application.properties`에 `app.upload.root-dir`, multipart 용량 제한 추가
- **알려진 문제 (다음 세션 최우선 — 독립 과제 진행 중)**: `./gradlew test` 91개 중 **3개 FAIL** —
  `AdminEpisodeControllerIntegrationTest`의 상태 전환 테스트 3개(`updateStatus_draftToPreview_returns200`,
  `updateStatus_previewToPublic_returns200`, `updateStatus_draftToPublic_returns200`, 261~291번째 줄)가
  "이미지 0장이면 전환 거부" 규칙 때문에 깨짐(이 테스트들은 이미지 없이 회차만 만들고 전환을
  요청해서 전부 409가 나옴 - 그 규칙보다 먼저 작성된 테스트라 전제가 깨짐). 도윤이 원인은 스스로
  찾음(해당 줄 정확히 지적). 힌트도 이미 줌: `EpisodeImageRepository`를 테스트에 `@Autowired`로 추가하고,
  `newEpisode`(164번째 줄)처럼 `EpisodeImage.builder()...save()`로 이미지 1장을 미리 넣어두는 헬퍼를 만들어서
  3개 테스트에 적용.
  **→ 2026-11-30에 완전히 해결됨** (아래 "2026-11-30 세션 결과" 참고, `./gradlew test` 99개 전체 BUILD SUCCESSFUL)
- **업로드 API 통합 테스트 → 2026-11-30에 완료**(아래 "2026-11-30 세션 결과" 참고, `AdminEpisodeImageControllerIntegrationTest` 11개,
  실제 파일 디스크 저장 확인 + 재업로드 전체 교체 과정에서 **실제 버그 발견·수정**함). 아직 안 한 것: 코드 설명 4~5개 클래스, 이해도 퀴즈, 독립 과제

## 2026-11-30 세션 결과 / 다음 세션 시작점 (아래 모든 "다음 할 일" 목록보다 우선)
- 학습(코드 변경·테스트 실행 없음) + **같은 날 이어진 세션에서 독립 과제 완료**(아래 둘째 항목)
- 복습(접근 규칙): 비회원의 PUBLIC 3화 401 / DRAFT 404 정답(4/5). 회원의 DRAFT 5화는 403으로 오답(1/5, 정답 404).
  "`checkReadable`의 DRAFT `filter`를 지우면?"은 어느 `if`에도 안 걸린다는 것까지 맞힘(4/5, 200 노출은 AI가 보충)
- 보류 항목 재도전(`revoke()`를 만료 검사 위로 이동): 첫 호출(만료 401 + `noRollbackFor`로 폐기 커밋)과
  두 번째 호출(88행 → 전체 로그아웃)을 힌트로 맞힘 → 2등급. 남은 것: "왜 잘못인가"(만료 토큰은 발급에 쓰인 적이
  없는데 정상 사용자를 탈취범으로 오판). 아래 11-28 보류 기록의 "롤백 → 폐기 안 됨"은 현재 코드 흐름이 아님
- **독립 과제 완료(빈칸 과제, 2등급→혼자 완성)**: `AdminEpisodeControllerIntegrationTest`에
  `EpisodeImageRepository` 주입 + `saveImage(Episode)` 헬퍼(`EpisodeImage.builder().episode(__).order(1).path(__).build()`)를
  도윤이 직접 작성, 실패하던 상태 전환 테스트 3개(`updateStatus_draftToPreview_returns200` 등 261~303번째 줄)에
  `saveImage(ep);` 호출을 요청 전에 추가. AI는 질문·힌트만 제공(place to put the method, EpisodeImage 필드 확인
  유도), 코드는 도윤이 작성. 과정 중 Builder 패턴을 스스로 "내부 보조 객체"로 정확히 추론(`@Builder`가
  생성하는 `EpisodeImageBuilder` 내부 클래스, `protected` 생성자라 `new`가 막혀 있다는 것까지 설명 후 이해).
  `./gradlew test` 전체 **99개 BUILD SUCCESSFUL** 확인 (`DB_PASSWORD`, `JWT_SECRET` 둘 다 필요)
- **업로드 API 통합 테스트 작성 + 실제 버그 발견·수정(같은 날 이어진 세션, 커밋 8daca04)**:
  `AdminEpisodeImageControllerIntegrationTest` 11개(정상 업로드/파일 디스크 저장 확인/재업로드 전체 교체/
  404·409/파일 검증 400 4종) 작성, 사용자 승인 받은 테스트 케이스 목록대로 AI가 초안 작성(지침 3번 — 테스트
  코드 초안은 AI가 작성 가능). 재업로드 테스트가 실제로 **`uq_episode_images_episode_order` UNIQUE 제약 위반**을
  잡아냄 — 원인은 `EpisodeImageService.upload()`에서 `deleteByEpisodeId()`(지연 처리)보다 `saveAll()`의
  INSERT(`IDENTITY` 전략이라 id를 즉시 알아야 해서 flush 대기 없이 바로 실행)가 먼저 DB에 도착해서, 아직 안
  지워진 기존 행과 새 행이 같은 `(episode_id, order)` 키로 충돌. 도윤이 원인을 스스로 추론함
  (①IDENTITY라 id를 즉시 알아야 한다 → ②그래서 INSERT는 대기 없이 즉시 실행된다 → ③DELETE는 평범하게
  대기 중이라 기존 행이 아직 남아있다 → ④그 상태에서 INSERT하면 UNIQUE 위반, 순서는 힌트 3단계 필요).
  수정은 `deleteByEpisodeId(episodeId);` 다음 줄에 `episodeImageRepository.flush();` 한 줄 추가 — 도윤이
  직접 작성. `./gradlew test` 전체 **110개 BUILD SUCCESSFUL** 확인. 10MB 초과 파일 테스트는 서블릿 레벨
  `max-file-size` 제한에 먼저 걸려 400으로 떨어짐(서비스 코드의 자체 검증까지 안 가도 결과는 동일해서 문제 없음)
- 다음 순서:
  1. 복습: ① 로그인 회원이 DRAFT / PREVIEW 회차를 요청할 때의 코드와 이유(상황 바꿔서)
     ② 보류 항목 10분: 만료 토큰 재시도로 전체 로그아웃되는 것이 왜 문제인지 본인 말로
  2. `/error` 401 변환 의심 문제를 실제 서버로 확인 후 설계 승인받고 수정
  3. 이미지 업로드·조회 API 코드 설명(한 클래스씩), `uploads/` `.gitignore` 추가 결정

## 2026-11-30 세션 결과 (이어진 작업 - Phase 2 잉크/미션 착수, 커밋 665a39a)
- **요구사항 분석 완료 (도윤이 결정)**: 가입 시 잉크 4개 무료 지급. 일일 미션 — 그날 **안 읽은 회차**를
  **끝까지(마지막 컷까지)** 읽으면 완료(재독은 인정 안 함, 그냥 열기만 하는 건 거부 — 이유: 열고 바로
  닫는 악용 방지 + Phase 3 "순차 단서 수집"에 필요한 완독 신호를 미리 만들어두는 효과). **3일 연속** 성공하면
  잉크 2개, **한 달에 한 번만**(매달 1일 리셋). 도윤이 직접 수정한 요구사항: 스트릭이 **월 경계를 넘기면
  실패** (예: 11/29·30·12/1 연속이어도 12/1엔 1일째로 리셋, 3일 채움이 아님) — AI 초안엔 없던 조건, 도윤이
  명시적으로 추가 요청함
- **설계 승인 완료**: `users`에 컬럼 4개(`ink_balance`/`mission_streak_days`/`last_mission_date`/
  `last_claimed_month` — 전부 유저 1명당 값 하나뿐이라 컬럼으로, "이번 달에 받았는지"를 문자열 비교로 판단해서
  매달 1일 전체 유저 리셋 배치가 필요 없게 함) + 새 테이블 `episode_read_history`(`UNIQUE(user_id, episode_id)`
  로 평생 1번만 완독 인정). 도윤이 먼저 "컬럼으로 추가할까?"를 제안했고, AI가 "1:N인 읽음 이력만 별도 테이블"
  이라는 트레이드오프를 보충해서 확정
- **구현 완료(AI 작성, 아직 도윤 코드 설명·이해도 퀴즈 전)**: `V7__add_ink_and_mission.sql`,
  `com.mytoon.backend.mission.{entity,repository,service}`(새 최상위 패키지 — `oauth`처럼 User/Webtoon
  어느 한쪽 전용이 아니라서 분리), `MissionService.completeEpisode()`/`applyMissionProgress()`/`nextStreak()`,
  `User.addInk()`/`recordMissionDay()`/`markMonthClaimed()`, `EpisodeController`에
  `POST .../episodes/{episodeId}/complete` 추가. 컴파일·전체 테스트(110개) 리그레션 없음 확인했지만
  **미션 기능 자체의 테스트는 아직 하나도 없음**(수동 검증도 안 함)
- **자체 발견 버그 1건(구현 중 즉시 수정, 도윤에게 아직 설명 안 함)**: `nextStreak()` 초안에 "오늘 이미
  처리됐으면 그대로 유지" 분기가 빠져 있어서, 하루에 새 회차를 2개 이상 읽으면 두 번째 읽을 때 스트릭이
  엉뚱하게 1로 리셋되는 버그였음 — 코드 작성 중 자체 리뷰로 발견, 테스트로 발견한 게 아니라서 **실제로
  검증된 적은 없음** (다음 세션에 테스트로 확인 필요)
- **예측 질문 1개 성공**: "11/29,30,12/1 연속으로 읽으면 12/1엔 며칠째?" → 도윤이 "1일째(실패)"로 정답
- **코드 설명 중단**: `MissionService.applyMissionProgress()`가 `user`를 수정하는데 `userRepository.save()`가
  안 보이는 이유(Dirty Checking) 질문을 던진 직후, 프론트 작업 요청으로 세션이 중단됨
  → **2026-12-01에 이어서 완료** (아래 "2026-12-01 세션 결과" 참고)
- **프론트엔드: 두 번째 작품(그 시절의 나) "준비중" 티저 추가** — 실제 백엔드 등록은 아직 안 함(도윤이
  "일단 프론트에만" 이라고 확정). `mock/data.ts`에 `mockWebtoonComingSoon` 추가, `HeroBanner`/`WebtoonCard`에
  `comingSoon` prop 추가해 배지 + 버튼/카드 클릭 비활성화(`pointer-events: none`). 포스터 파일명이 한글+공백
  이라 `poster-2.png`로 변경. Playwright로 히어로 슬라이드 2장 + 탐색 그리드 스크린샷 확인함(배지·비활성
  스타일·레이아웃 전부 정상). 제목/장르/태그라인/소개문구는 도윤이 직접 제공
- 다음 순서:
  1. **코드 설명 이어서**: Dirty Checking 질문(위 참고)부터 시작 → `MissionService` 나머지 흐름 설명 →
     이해도 퀴즈 2~3개(스트릭 리셋 조건, 월 경계, 중복 완독 방지 등)
  2. 미션 기능 통합 테스트 작성(`MissionService` 또는 `EpisodeController`의 `/complete` 엔드포인트 대상) —
     자체 발견한 "하루 2개 이상 읽기" 버그가 실제로 고쳐졌는지 테스트로 확인 필요
  3. 독립 과제 후보: `nextStreak()` 같은 날짜 비교 로직 직접 변형해보기, 또는 보상 지급 조건 변경 시나리오
  4. 그 다음 Phase 2: 미리보기 회차를 잉크로 구매하는 흐름(요구사항 분석부터)

## 2026-12-01 세션 결과 (미션/잉크 코드 설명 재개 + 통합 테스트 작성, 커밋 전)
- 지난 세션에서 끊긴 지점부터 이어서 진행(처음부터 다시 설명하지 않음): `completeEpisode()`의 `@Transactional`
  범위가 private 메서드 `applyMissionProgress()` 호출까지 포함한다는 것, 영속 상태인 `user`가 **트랜잭션
  커밋 시점**에 dirty checking으로 자동 UPDATE된다는 것을 설명 → 도윤이 핵심(트랜잭션 범위, `save()`가
  불필요한 이유)을 혼자 정확히 설명함(타이밍만 "메서드 실행 중"→"커밋 시점"으로 보정)
- `nextStreak()`의 4분기(①null·생애 첫 성공 ②오늘 이미 처리됨·유지 ③어제+같은 달·+1 ④그 외·1로 리셋) 설명 +
  응용 퀴즈: "11/29 성공 → 11/30 건너뜀 → 12/1 완독" 시나리오에서 분기(④)와 결과(streak=1)를 혼자 정답
- 중복 완독 방지(`completeEpisode()`의 `existsByUserIdAndEpisodeId` 체크) 퀴즈: 결론(재호출해도 streak·ink
  불변)은 맞았으나 처음엔 "잉크 재구매"(아직 없는 기능)로 혼동 → 힌트(`EpisodeReadHistory`의
  `UNIQUE(user_id, episode_id)`) 후 "체크가 없으면 두 번째 INSERT가 UNIQUE 위반 → 500 에러"로 정정
- **이해도 등급**: Dirty Checking 전체 흐름 3(혼자 해결) / `nextStreak()` 날짜 건너뛰기 응용 3(혼자 해결) /
  중복 완독 방지 메커니즘 2(힌트로 해결)
- **학습 완료**: `MissionService`의 핵심 흐름(Dirty Checking, `nextStreak()`, 중복 완독 방지)은 학습 완료로 분류
- **미션 기능 통합 테스트 작성 완료**: `MissionServiceTest`(6개, `com.mytoon.backend.mission.service`) —
  3일 연속→잉크 지급 / 같은 회차 재호출 시 streak·ink 불변 / 같은 날 다른 회차 2개 완독해도 스트릭 안 깨짐
  (자체 발견했던 버그 재발 방지) / 이번 달 이미 보상 받았으면 재지급 안 됨 / 월 경계 스트릭 리셋 / 존재하지
  않는 회차 404. 테스트 케이스 목록은 도윤이 먼저 제안(3개) → AI가 "한 달에 한 번만" 보상 제한, "인증·권한/
  잘못된 입력" 카테고리(404)를 보충 질문으로 유도해 6개로 확정
- **코드 변경**: `MissionService.nextStreak()`/`applyMissionProgress()`를 `private`→패키지 전용으로 낮춤(동작
  변화 없음). 이유: 둘 다 `completeEpisode()`를 거치면 실제 `LocalDate.now()`에 묶여서, "어제" 관련 날짜
  테스트가 실행 날짜에 좌우됨(특히 오늘처럼 매달 1일에 실행하면 "어제"가 항상 다른 달이 되어버림) — 테스트에서
  날짜를 직접 주입할 수 있게 가시성만 낮춤
- **독립 과제 완료(빈칸→디버깅까지, 2등급)**: `completeEpisode_episodeNotFound_throws404` 테스트를 빈칸으로
  제시 → 도윤이 1차 시도에서 인자 순서 오류(`userId`/`episodeId` 자리 바꿔 넣음) + IDE 자동완성이 잘못 잡아준
  엉뚱한 예외 클래스(`ChangeSetPersister.NotFoundException`)를 섞어 넣음 → 힌트 2번(인자 순서는 시그니처
  재확인 유도, 예외 클래스는 실제 코드 줄 다시 보여줌) 후 정확히 수정(`ResponseStatusException`+
  `HttpStatus.NOT_FOUND`)
- **실행 중 실제로 찾은 버그 1건**: 처음 작성한 1번·4번 테스트가 `completeEpisode()`를 통해 "어제"를
  `LocalDate.now().minusDays(1)`로 상대 계산했는데, 실제 실행일이 12/1이라 "어제(11/30)"가 다른 달이 되어
  월 경계 로직(④번 분기)에 걸려 테스트가 실패함 — 도윤이 "다른 달로 넘어가서"로 원인을 스스로 추론.
  수정: 두 테스트를 `completeEpisode()` 대신 방금 패키지 전용으로 연 `applyMissionProgress(user, 고정날짜)`를
  직접 호출하도록 변경해 날짜를 하드코딩(`2026-06-14`→`2026-06-15`, 같은 달). 트레이드오프: 이 두 테스트는
  더 이상 DB 영속화까지는 확인하지 않음(2·3번 테스트가 `completeEpisode()`로 그 부분은 커버)
- **환경 이슈**: 처음 `116 tests completed, 93 failed`로 나왔던 건 셸에 `DB_PASSWORD`가 없어서 Spring
  컨텍스트가 대량으로 못 뜬 것(기존에 알려진 한계, 2026-11-22 기록 참고) — AI가 셸 환경변수를 확인해 원인
  지적, 도윤이 비밀번호 제공 후 재실행하여 확인
- **무관한 발견(오늘 안 고침)**: `JwtTokenProviderTest.validateToken_tamperedToken_returnsFalse`가 한 번
  FAILED로 떴다가 재실행 시 통과함 — 마지막 글자를 바꿔서 서명을 위조하는 방식인데, base64 인코딩상 마지막
  글자의 일부 비트가 디코딩 결과에 영향을 안 줘서 우연히 같은 바이트로 디코딩될 때 변조가 감지 안 되는
  드문 경우로 추정(코드 리딩 추정, 확정 안 됨). 오늘 작업과 무관해서 고치지 않고 기록만 남김
- `./gradlew test` 전체 **116개 BUILD SUCCESSFUL** 확인 (`DB_PASSWORD`, `JWT_SECRET` 둘 다 필요)
- 다음 순서:
  1. 독립 과제 후보: `nextStreak()` 같은 날짜 비교 로직 직접 변형해보기, 또는 보상 지급 조건 변경 시나리오
  2. `JwtTokenProviderTest`의 tampered 토큰 테스트 불안정성 — 재현되면 그때 원인 제대로 파고들 것
  3. 그 다음 Phase 2: 미리보기 회차를 잉크로 구매하는 흐름(요구사항 분석부터)

## 2026-12-02 세션 결과 (Phase 2 — 미리보기 회차 잉크 구매 API, 커밋 bfdcedf/bd1b3a6/9e64d79)
- **요구사항 분석 완료 (도윤이 결정, Socratic 질문으로 단계별 진행)**: PREVIEW 회차를 클릭하면 모달로
  "잉크 사용이 필요한 회차" 안내 → 잉크 충분하면 "잉크 사용하기", 부족하면 "충전하기"(→ 일일 미션 안내로
  연결, 실제 결제/다른 충전 수단은 범위 밖으로 명시적으로 제외). 이미 구매한 회차는 PUBLIC 전환 전까지
  모달 없이 바로 입장(재구매·추가 차감 없음). "미리보기 최대 2회차까지"는 독자별 구매 개수 제한이 아니라
  **작품당 PREVIEW 회차 자체를 1~2개로 운영**하겠다는 뜻이라는 걸 도윤이 직접 정정 → 구매 개수 제한
  로직 자체가 불필요해짐
- **동시성 설계(도윤이 단계적으로 직접 도달)**: "잉크 사용하기"를 두 번 거의 동시에 누르면 어떻게 되는지
  질문 → 도윤이 "둘 다 통과해서 2번 차감될 것 같다"로 race condition을 스스로 짚음 → 해결 방향으로
  `episode_purchases` 테이블에 `UNIQUE(user_id, episode_id)`(`episode_read_history`와 동일 패턴) 제안 →
  경쟁에서 진 요청을 에러로 보여줄지(A안) 성공처럼 처리할지(B안) 물었을 때 "이미 성립된 구매에 에러 띄우면
  기분만 나쁘다"는 이유로 B안 선택
- **설계 승인 완료**: 새 테이블 `episode_purchases`(`user_id`/`episode_id`/`purchased_at`,
  `UNIQUE(user_id, episode_id)`, 가격 컬럼은 지금 고정값이라 안 넣음 - YAGNI). `User.spendInk()`는
  `Episode.updateStatus()`와 같은 이유로 **단순하게**(검사 없음), "잉크 충분한가" 검사는 서비스 계층에 둠
  (엔티티에 HTTP 예외를 안 섞고, 나중에 다른 맥락—예: 관리자 강제 환불—에서도 재사용 가능하게). 엔드포인트
  `POST /api/webtoons/{webtoonId}/episodes/{episodeId}/purchase`, 응답 `{"inkBalance": N}`
- **구현 완료**: `V8__create_episode_purchases.sql`, `EpisodePurchase`/`EpisodePurchaseRepository`
  (`webtoon` 패키지 — 완독 기록과 달리 "에피소드 접근 권한" 개념이라 `mission`이 아닌 `webtoon`에 배치),
  `User.spendInk()`, `EpisodeController.purchase()` + `userId(Authentication)` 헬퍼(기존 `isLoggedIn`
  boolean 기반 호출을 전부 `Long userId`로 교체), `EpisodeQueryService`/`EpisodeImageQueryService`가
  `isLoggedIn` 대신 실제 구매 여부(`existsByUserIdAndEpisodeId`)로 PREVIEW 접근·`accessible`/`INK_REQUIRED`
  판단. `EpisodePurchaseService.purchase()`는 **AI가 TODO 5개로 스캐폴딩만 만들고 도윤이 전부 직접 작성**
  (PREVIEW 아니면 409 / 이미 구매면 잉크 안 건드리고 반환 / 잉크 부족 409 / `TransactionTemplate` 안에서
  차감+저장+`flush()` / `DataIntegrityViolationException` catch 시 DB에서 잔액 재조회) — **3등급(거의 혼자
  완성, 주석 용어 1곳만 수정 지도)**. `EpisodeImageService.upload()`의 `TransactionTemplate` 패턴을 그대로
  재사용(self-invocation 문제 회피 목적도 동일)
- **예측 질문 성공**: "잉크 4개 보유 중 구매 → 재요청" 시나리오에서 두 응답 모두 `inkBalance: 2`(차감 후
  그대로 유지)로 정확히 예측
- **이해도 퀴즈 2개**: ① 회차별로 다른 가격이 필요해지면 어디를 고쳐야 하는가 — 처음엔 "Service만 고치면
  됨"으로 막연했다가 힌트 후 "`Episode` 엔티티에 가격 컬럼 추가" 정답(2등급). ② `flush()`를 안 하면 생기는
  문제 — 처음엔 오답("데이터가 쌓이나")이었다가 힌트(커밋 시점에 지연된 INSERT가 실패하면?) 후 "catch가
  못 잡을 수 있다"로 정답(2등급) — 실제 이유는 커밋 중 발생하는 제약 위반은 Spring이
  `DataIntegrityViolationException`이 아니라 `TransactionSystemException`으로 포장해서 던지기 때문
  (AI가 이 내부 동작은 직접 설명, 도윤은 "못 잡을 것 같다"는 결론까지만 스스로 추론)
- **테스트 작성 완료**: `EpisodePurchaseControllerIntegrationTest` 6개(정상 구매/재구매 멱등/잉크 부족 409/
  PREVIEW 아닌 회차 409/비회원 401/존재하지 않는 회차 404) — `EpisodeControllerIntegrationTest`처럼
  고정 `userId=1L` 대신 **실제 `User` 엔티티를 매 테스트마다 생성**(`User.builder().inkBalance(n).build()`로
  잉크 잔액을 직접 지정) — 구매 로직이 실제 DB의 유저 잔액을 읽기 때문에 고정 id로는 검증 불가능했음.
  `./gradlew test` 전체 **122개 BUILD SUCCESSFUL**
- **커밋 3개로 분리**: 스캐폴딩(bfdcedf, TODO 비워둔 채로 커밋 — 도윤이 "커밋 먼저" 요청) →
  `purchase()` 구현(bd1b3a6) → 테스트(9e64d79). `codex.note`/`output/`는 매번 untracked로 제외(용도
  불명, 이번 작업과 무관)
- **다음 세션 시작 시 최우선 복습**: `flush()` — 도윤이 직접 "더 공부해야 할듯, 다음엔 flush 알고 시작하자"고
  요청함. Hibernate가 SQL을 "할 일 목록"에 쌓아뒀다가 언제 실제로 DB에 보내는지(AUTO 플러시 시점: 커밋 전,
  또는 JPQL/Criteria 쿼리 실행 전 — 이번처럼 명시적으로 부르지 않아도 결국 나가긴 하지만 **그 타이밍이
  catch 블록 안인지 밖인지가 갈린다**는 것), 그리고 그게 왜 `TransactionSystemException` vs
  `DataIntegrityViolationException` 포장 차이로 이어지는지부터 다시 설명하고 시작할 것
- **⚠ 2026-12-05 정정 (위 퀴즈 ②의 AI 설명은 틀렸을 가능성이 큼, 코드 리딩 기준·실행 미검증)**:
  `EpisodePurchase`는 `GenerationType.IDENTITY`라서 INSERT가 `save()` 순간 즉시 DB로 나감(11-30 이미지
  재업로드 버그와 같은 원리) → UNIQUE 위반은 `save()` 줄에서 터지므로 `flush()`가 없어도 catch가 잡음.
  `flush()`가 실제로 내보내는 건 대기 중인 `spendInk()`의 UPDATE뿐. 또 커밋도 `transactionTemplate.execute()`
  안(=try 블록 안)에서 일어나므로 "커밋 때 터지면 catch 밖"이라는 설명도 틀림. 커밋 시점 예외가
  `DataIntegrityViolationException`으로 변환되는지 `TransactionSystemException`인지는 미확인
- **flush 복습 (2026-12-05, 보류)**: flush 정의("쌓인 SQL을 지금 DB로 보냄")는 정확(맞음). "save의 INSERT도 flush 때
  간다"는 IDENTITY 예외를 놓침 → 설명 후 "IDENTITY는 DB가 id를 만들어서 바로 보낸다"까지 이해, SEQUENCE면
  flush 줄에서 터진다는 것도 정답. 다만 한 번에 개념을 너무 많이 던져서(SEQUENCE·커밋 시점·예외 타입)
  도윤이 혼란스러워함 → **다음엔 핵심 한 줄씩, 말보다 실행 로그로 보여주기**. 실험(SQL 로그로 INSERT가
  UPDATE보다 먼저 나가는지 확인, `purchase_withEnoughInk_deductsTwoInk` + 환경변수
  `LOGGING_LEVEL_ORG_HIBERNATE_SQL=DEBUG`)은 로컬 PostgreSQL 서비스(`postgresql-x64-18`)가 꺼져 있어
  못 돌림(시작 유형은 자동인데 Stopped, 켜려면 관리자 권한 필요) → 다음 세션에 DB 켜고 이 실험부터
- **내 잉크 잔액 조회 API (2026-12-05, 커밋 전, 테스트 미실행 — DB 꺼져 있어 컴파일만 확인)**:
  구매 모달이 "사용하기/충전하기"를 고르려면 구매 **전에** 잔액을 알아야 하는데 조회 API가 없다는 구멍을
  발견 → 도윤이 "알려주는 API를 만든다" + 주소 `GET /api/me/ink`를 직접 결정(URL에 userId 없음 — 토큰에서
  꺼낸다는 것까지 답함, IDOR 위험은 AI가 설명). AI 제안·승인: 비회원 401(SecurityConfig `anyRequest`가 처리),
  DB에 회원 없음 404. 새 파일: `MeController`, `InkBalanceResponse`, `UserQueryService`(조회 전용, AuthService와 분리),
  `MeControllerIntegrationTest` 3개(200/401/404). `getInkBalance()` 본문은 **도윤이 빈칸 2개를 혼자 채움**
  (`userId`, `NOT_FOUND`). 해석 질문에서 "없으면 메시지를 반환" → "예외를 던진다"로 보정.
  예측 질문: "MeController에 isLoggedIn이 없으면 비회원은?" → 처음엔 "에러 난다"(위치 불명, 2/5), 힌트(SecurityConfig
  4줄) 후 "`anyRequest().authenticated()`에 걸려 401, 컨트롤러 도달 안 함" 정답(4/5)
- 다음 순서:
  0. PostgreSQL 켠 뒤: `./gradlew test` 전체 실행(MeControllerIntegrationTest 포함) → flush 실험(보여주기만, 질문 1개)
  1. 프론트 연동: PREVIEW 클릭 모달(`GET /api/me/ink`로 잔액 조회 → 잉크 사용하기/충전하기 분기), 구매 성공 후 잔액 갱신
  2. Phase 2 남은 항목: 예약 무료 공개(공개 일시 컬럼, V6 설계 결정에 미뤄둔 부분), 사용/구매 내역 조회 화면
  3. `JwtTokenProviderTest`의 tampered 토큰 테스트 불안정성 — 재현되면 원인 파고들기 (2026-12-01부터 보류 중)
  4. ~~`/error` 401 변환 의심 문제~~ **→ 2026-12-06에 실제 서버로 확인·수정 완료** (아래 "2026-12-06 세션 결과" 참고)

## 2026-12-06 세션 결과 (`GET /api/me/ink` 코드 설명 + 프론트 구매 연동 + `/error` 401 버그 실제 확인·수정)
- **GitHub pull**: 다른 환경(2026-12-05)에서 작업한 `GET /api/me/ink` 커밋을 pull. 로컬 `CLAUDE.md`에 커밋 안 된
  변경(디버깅 훈련 방식 섹션)이 있어 먼저 커밋 후 merge(자동 병합, 충돌 없음). `./gradlew test` 전체 **125개
  BUILD SUCCESSFUL** 확인(`MeControllerIntegrationTest` 3개 포함, 지난 세션에 테스트 미실행이었던 것 실행 완료)
- **코드 설명 완료 (`MeController`/`UserQueryService`/`InkBalanceResponse`)**: 실행 흐름(Controller→Service→
  Repository→DB) + `EpisodeController.userId()` 헬퍼와 비교(혼합 접근 엔드포인트는 `isLoggedIn()` 분기 필요,
  `/api/me/**`는 `anyRequest().authenticated()`가 이미 걸러줘서 불필요). 이해도 퀴즈: ①`(Long) getPrincipal()`
  캐스팅을 비회원이 통과하면 `ClassCastException`→500(힌트 후 정답, 2등급) ②`.orElseThrow()` 없이 `.get()`만
  쓰면 `NoSuchElementException`→500(힌트 후 정답, 2등급) ③정지 회원 403 추가 시 수정 위치(바로 정답, 3등급)
  ④`catch` 없이 404가 나가는 이유 — `ResponseStatusException`을 Spring의 기본 `ResponseStatusExceptionResolver`가
  처리한다는 것(설명 후 본인 말로 요약 성공). **[[feedback_hint_style]] 메모리 신규 저장**: 힌트가 정답 필드명을
  직접 언급해서 사용자가 중단시킴 — 이후 힌트는 개념/방향만 묻고 필드명은 언급 안 하도록 수정
- **프론트 연동 요구사항·설계 (도윤이 단계적으로 결정)**: "사용하기"는 PREVIEW 뷰어 화면 안에, "충전하기"는
  Header의 로그인 유저 영역에 항상 보이게 분리 배치. 잉크 잔액 상태는 `AuthContext`에 필드 추가 대신 **별도
  `InkContext` 분리**로 결정(AI가 백엔드 `AuthService`/`UserQueryService` 분리와 같은 원칙으로 추천, 도윤이 모른다고
  해서 설명 후 선택). "충전하기"는 지금은 결제가 없어 간단한 안내 팝업(alert)만, 전용 화면은 나중에
- **구현**: `frontend/src/api/me.ts`(`fetchInkBalance`), `frontend/src/api/episodes.ts`에 `purchaseEpisode`/
  `PurchaseError` 추가, `frontend/src/ink/InkContext.tsx`(신규, `AuthContext`와 분리된 잉크 잔액 전용 Context),
  `useEpisodes` 훅이 `refetch`도 반환하도록 변경(튜플 `[state, refetch]`, 호출부 3곳 전부 수정), `Header`에
  잉크 잔액+"충전하기" 버튼, `EpisodeViewerPage`의 INK_REQUIRED 잠금 화면에 "잉크로 사용하기" 버튼(구매 성공 시
  `refreshInk()`+`refetchEpisodes()`로 Header·본문 동시 갱신, 409는 "잉크 부족" 안내)
- **백엔드 DTO 변경(승인 받고 진행)**: `EpisodeAccessResponse`에 `id`(Long) 필드 추가 — 구매/완독/이미지 API가
  받는 건 `episodeNumber`가 아니라 실제 DB id인데, 독자용 회차 목록 응답에 그 id가 없어서 프론트가 구매
  API를 호출할 방법이 없었던 구멍을 프론트 작업 중 발견. `EpisodeQueryService.toResponse()` 두 곳에 `episode.getId()`
  추가. 기존 테스트는 `jsonPath`로 특정 필드만 확인하는 방식이라 영향 없음(125개 그대로 통과)
- **실제 브라우저 테스트로 버그 2건 발견·수정**:
  1. `InkContext.refresh()`가 실패를 처리 안 해서 unhandled promise rejection(프론트 개발자 콘솔에 노출) — 바로 `try/catch` 추가
  2. **2026-11-28부터 "미확인 추정"으로 보류 중이던 그 문제를 실제 서버로 재현·확인함**: `/api/webtoons/**`가
     `permitAll()`인데도 존재하지 않는 webtoonId 요청 시 401이 응답됨(코드는 404를 던지는데). 원인:
     `ResponseStatusException`이 터지면 서블릿이 `/error`로 내부 재이동(forward)하는데, 이 이동도 필터 체인을
     다시 통과해서 `anyRequest().authenticated()`에 걸려 401로 덮어써짐(Security는 포워드된 디스패치에도
     기본 적용됨). 도윤이 여러 힌트 후 본인 말로 정리: "서버가 에러 처리하러 /error로 이동하는데, 그 이동
     자체가 인증 검사에 걸려서 401이 된다" (2등급). **수정**: `SecurityConfig`에
     `.dispatcherTypeMatchers(DispatcherType.ERROR).permitAll()` 추가(경로 기반 `/error` permitAll보다 더
     안전 — 에러 페이지 경로가 바뀌어도 안 깨짐). `./gradlew test` 125개 그대로 통과, 실제 서버 curl로
     404 정상 응답 재확인 완료
  3. (버그는 아니지만) 개발 중 **포트 충돌** 발견: 이전 세션에서 경로 오류로 죽지 않고 남아있던 Vite 프로세스가
     5173을 점유해서 새 dev 서버가 5174로 올라갔고, 백엔드 CORS 허용 origin(`5173` 고정)과 안 맞아 CORS
     에러가 났음 — 코드 문제가 아니라 좀비 프로세스 때문이었음, 프로세스 정리 후 해결
- **한계(다음 세션 과제)**: 로컬 Postgres `mytoon` DB에 `webtoons`/`episodes`가 **0행**(지금까지 전부 프론트
  mock이었고, 관리자 API로 실제 등록한 적이 없음) + "로그인 mock" 버튼이 가짜 토큰이라 백엔드 인증이 안 됨
  → **구매 버튼 클릭까지 실제 브라우저로 끝까지 검증은 못 함**(사용자 승인하에 범위에서 제외, 백엔드 로직은
  `EpisodePurchaseControllerIntegrationTest` 6개로 이미 검증됨)
- 다음 순서:
  1. 실제 작품/회차 데이터를 관리자 API로 등록(최소 1화 PUBLIC + 2화 PREVIEW) + 실제 로그인 수단(OAuth 앱
     등록 또는 테스트용 JWT) 확보 → 그 다음에야 구매 버튼 끝까지 브라우저로 검증 가능
  2. Phase 2 남은 항목: 예약 무료 공개(공개 일시 컬럼, V6 설계 결정에 미뤄둔 부분), 사용/구매 내역 조회 화면
  3. `JwtTokenProviderTest`의 tampered 토큰 테스트 불안정성 — 재현되면 원인 파고들기 (2026-12-01부터 보류 중)
  4. flush 실험(SQL 로그로 INSERT/UPDATE 순서 확인) — 로컬 PostgreSQL 서비스가 꺼져 있어 미실행 상태 계속 보류 (2026-12-05부터)

## 2026-12-06 세션 결과 (이어서 — 실제 브라우저 E2E 검증 + Phase 2 "예약 무료 공개" 기능, 커밋 전)
- **실제 브라우저 구매 흐름 끝까지 검증 완료** (위 "다음 순서" 1번 해결): 로컬 DB에 `webtoons`/`episodes`가
  0행이던 문제를 해결하기 위해, 커밋 안 되는 일회성 테스트(`ManualSeedSetup`, 실행 후 즉시 삭제)로 실제
  ADMIN/USER 유저를 만들고 `JwtTokenProvider`로 진짜 유효한 토큰을 발급받음 → 그 토큰으로 관리자 API 호출해
  실제 작품("국가특별대응단", id=1510) + 회차 2개(1화 PUBLIC, 2화 PREVIEW, 각 이미지 1장) 등록 → curl로
  구매 API 전체 흐름 확인 → Playwright로 그 리더 토큰을 `localStorage`에 직접 주입(mock 로그인 대신 실제
  토큰 사용)해서 실제 브라우저에서 PREVIEW 잠금 화면 → "잉크로 사용하기" 클릭 → 잠금 해제 + Header 잉크
  잔액(4→2) 실시간 갱신까지 전부 스크린샷으로 확인. `mockWebtoon.id`를 테스트용으로 1510으로 잠깐 바꿨다가
  확인 후 1로 원복(커밋 안 됨). 콘솔 에러 0건. 남겨둔 테스트용 데이터(ADMIN/리더 계정, 작품 1510)는 로컬
  DB에 그대로 있음 — 다음에도 재사용 가능
- **Phase 2 — 예약 무료 공개 기능 요구사항 분석 완료 (도윤이 Socratic 질문으로 단계별 결정)**:
  주 2회 연재(1개 PUBLIC 즉시 공개 + 1개 PREVIEW 잉크 구매), PREVIEW는 **PREVIEW 전환 시각 기준 +7일,
  시:분은 항상 00:00**(날짜만 의미 있음, 서버가 자동 계산 — 관리자가 날짜를 직접 입력하지 않음). 독자 화면은
  평소엔 기존 문구 그대로, **무료 전환 하루 전만** 별도 안내. **예약일이 되기 전엔 관리자 수동 PUBLIC 전환도
  막는다**(기존엔 언제든 수동 전환 가능했던 것에서 변경 — 예약일이 지난 뒤엔 수동 전환 허용, 스케줄러가
  늦어도 문제 없게)
- **새 개념 학습**: "스케줄러"(요청 없이 정해진 주기마다 스스로 실행되는 작업, Spring의 `@Scheduled`) —
  알람시계 비유로 설명 후 본인 말로 정확히 재설명 성공(3등급). DB 컬럼 타입 결정 과정에서 NULL 허용 여부
  (PREVIEW만 값 있음, 나머지는 NULL)와 DATE vs TIMESTAMP(시:분이 항상 고정값이라 의미 없다는 것)를 각각
  스스로 추론해 정답. 도윤이 스스로 좋은 판단도 함: "스케줄러가 `updateStatus()`를 그대로 호출해도 되는가"
  질문에 "문제없다"로 정확히 답함(스케줄러의 조회 조건 자체가 이미 날짜 통과 조건을 포함하므로 새로 만든
  409 차단 규칙에 스스로 걸릴 일이 없음)
- **설계 결정**: `episodes.free_release_at`(DATE, NULL 허용, V9 마이그레이션). 계산/차단 로직은 전부
  `EpisodeService.updateStatus()` 안에 추가(새 메서드로 안 쪼갬). 스케줄러(`EpisodeReleaseScheduler`,
  10분 주기)는 전용 레포지토리 쿼리(`findByStatusAndFreeReleaseAtLessThanEqual`)로 "예약일 지난 PREVIEW"를
  찾아 기존 `updateStatus()`를 그대로 재사용해 PUBLIC 전환. 독자 응답(`EpisodeAccessResponse`)에
  `releasingTomorrow`(boolean) 필드 추가, 관리자 응답(`EpisodeResponse`)에도 `freeReleaseAt` 노출
- **구현(핵심 조각 2개는 도윤이 직접 작성, 빈칸 과제)**: `updateStatus()`의 "예약일 전 수동 전환 차단" 조건과
  "PREVIEW 전환 시 오늘+7일 계산·저장" 두 줄. TODO 2(날짜 계산)는 **혼자 한 번에 정확히 작성**(3등급).
  TODO 1(차단 조건)은 두 가지 실수를 연달아 함 — ① `!= null` 체크를 빼서 `freeReleaseAt`이 없는 회차에서
  NPE 위험 ② `isBefore`/`isAfter` 방향을 반대로 씀(예약일이 "이미 지났을 때" 막아버리는 정반대 로직).
  구체적 날짜 예시(12/13 vs 12/14)로 두 번 다시 확인시켰지만 결합된 상태로는 혼란스러워해서, 결국 AI가
  완성 코드 제시 → 도윤이 그대로 받아들이고 이해함(**2등급, 다음에 비슷한 "null 체크 + 방향 비교" 조합이
  나오면 재확인 필요**). 새 파일: `EpisodeReleaseScheduler`, `V9__add_episode_free_release_at.sql`,
  `EpisodeReleaseSchedulerTest`(3개). 기존 파일 수정: `Episode`(필드+setter), `EpisodeRepository`(쿼리
  추가), `EpisodeQueryService`/`EpisodeAccessResponse`(releasingTomorrow), `EpisodeResponse`(freeReleaseAt),
  `MyToonApplication`(`@EnableScheduling`)
- **테스트**: `AdminEpisodeControllerIntegrationTest` 3개 추가(자동 날짜 계산 확인, 예약일 전 수동 전환
  409, 예약일 후 수동 전환 200), `EpisodeControllerIntegrationTest` 2개 추가(releasingTomorrow true/false).
  전체 `./gradlew test` **133개 BUILD SUCCESSFUL**(기존 125 + 신규 8). 실제 브라우저 검증은 이번엔 안 함
  (백엔드 로직만, 프론트 반영 전이라서)
- **프론트 `releasingTomorrow` 반영 (2026-12-06, 커밋 3897d57, 브라우저 확인 전)**: `api/episodes.ts`의
  `EpisodeAccessResponse`에 `releasingTomorrow: boolean` 추가, `EpisodeViewerPage`의 PREVIEW 잠금 화면에
  `reason === 'INK_REQUIRED' && releasingTomorrow`일 때만 "내일부터 무료로 볼 수 있어요!" 한 줄 추가(기존 설명
  문구·"잉크로 사용하기" 버튼은 그대로 유지), `EpisodeViewerPage.css`에 `.episode-viewer__lock-notice` 추가.
  **문구 방식(안내 줄 추가 + 구매 버튼 유지)은 도윤이 답하기 전에 AI가 임의로 정함** — 바꾸고 싶으면 변경.
  단순 UI 작업이라 코드 설명/퀴즈는 생략(지침 9번). `npm install` 후 `npx tsc -b` 통과(에러 0)까지만 확인.
  **실제 화면 확인은 못 함**: 로컬 PostgreSQL 서비스(`postgresql-x64-18`)가 꺼져 있고(AI가 `Start-Service`
  시도했으나 권한 부족) 셸에 `DB_PASSWORD`도 없었음
- **다음 세션 시작점 (화면 확인)**: ① 관리자 권한 PowerShell로 `Start-Service postgresql-x64-18` ② 셸에
  `DB_PASSWORD` 설정(비밀번호는 대화에 붙이지 말고 `! $env:DB_PASSWORD='...'`로) ③ 백엔드 실행 ④ 작품 1510
  2화(PREVIEW)의 `episodes.free_release_at`을 내일 날짜로 바꿔 "내일부터 무료" 문구가 뜨는지 Playwright로 확인
  (날짜를 내일이 아닌 값으로 두면 문구가 안 떠야 함 — 반대 경우도 확인) ⑤ 확인 후 `free_release_at` 원복
- 다음 순서:
  1. ~~위 화면 확인~~ **→ 2026-12-07에 완료** (아래 "2026-12-07 세션 결과" 참고)
  2. ~~Phase 2 남은 항목: 사용/구매 내역 조회 화면~~ **→ 2026-12-07에 완료** (아래 참고)
  3. `JwtTokenProviderTest`의 tampered 토큰 테스트 불안정성 — 재현되면 원인 파고들기 (2026-12-01부터 보류 중)
  4. flush 실험(SQL 로그로 INSERT/UPDATE 순서 확인) — 로컬 PostgreSQL 서비스가 꺼져 있어 미실행 상태 계속 보류 (2026-12-05부터)
  5. 복습 후보: "null 체크 + 날짜 비교 방향"이 결합된 조건문 — 이번에 2등급으로 남음, 상황 바꿔서 재확인할 것

## 2026-12-07 세션 결과 (releasingTomorrow 실제 브라우저 확인 + 구매 내역 조회 화면, 커밋 762b096/74d63d5)
- **GitHub pull**: 다른 환경에서 작업한 커밋 2개(`3897d57` PREVIEW 잠금화면 "내일부터 무료" 문구,
  `b5091c5` CLAUDE.md 갱신) fast-forward pull
- **releasingTomorrow 실제 브라우저 확인 완료** (2026-12-06 세션에서 미확인으로 남겨둔 항목): 로컬 PostgreSQL
  기동 확인, 지난 세션에 남겨둔 테스트 데이터(작품 1510, 리더 유저 id=99) 재사용. 2화(id=1255)의
  `free_release_at`을 내일 날짜로 임시로 바꾸고 기존 구매기록을 잠깐 지운 뒤, `JwtTokenProvider`로 새
  토큰을 발급해 Playwright로 `localStorage`에 주입 → PREVIEW 잠금 화면에 "내일부터 무료로 볼 수 있어요!"
  문구가 잉크 안내와 구매 버튼 사이에 정확히 렌더링되는 것을 스크린샷으로 확인(콘솔 에러 0건). 확인 후
  `free_release_at`/구매기록 전부 원상복구, 띄웠던 백엔드·프론트 서버도 종료
- **요구사항 분석 완료 (도윤이 Socratic 질문에 단계별로 답하며 결정)**: "사용/구매 내역 조회 화면"의 의미를
  "잉크 증감 내역"이 아니라 "**내가 산 회차 목록**"으로 명확히 함(잉크 잔액 자체는 숫자만 표시로 이미 충분).
  마이페이지(`/my`)는 나중에 다른 회원 정보도 들어갈 **공용 화면**으로 설계, 구매 내역은 그 안의 한 섹션.
  항목당 표시: 작품 제목+회차 제목/번호, 구매 날짜, 클릭 시 해당 회차로 이동(잉크 개수는 표시 안 함), 최신
  구매순 정렬, 빈 상태는 이모티콘+안내 문구. 예외 케이스도 직접 결정: PREVIEW 구매 후 무료(PUBLIC)로 풀린
  회차도 내역에서 사라지지 않고 계속 보이되 "무료 공개됨" 같은 표시를 추가하기로 함
- **설계 결정**: 새 테이블 없이 기존 3개 표(`episode_purchases`/`episodes`/`webtoons`)를 조인해서 가져오는
  것으로 직접 판단(새 표가 필요한지 질문에 스스로 "이미 있는 표 3개 연결하면 될듯"으로 정답). 엔드포인트
  이름(`/api/me/purchases`)도 기존 `/api/me/ink` 패턴을 보고 직접 제안. Repository는 `JOIN FETCH`로 한 번에
  조회(N+1 방지), 조회 전용 `EpisodePurchaseQueryService`를 쓰기 담당 `EpisodePurchaseService`와 분리.
  컨트롤러(`MePurchaseController`)는 `user` 패키지의 `MeController`가 아니라 **`webtoon` 패키지에** 둠 —
  처음엔 `MeController`에 추가했다가, `user` 패키지가 `webtoon` 패키지를 참조하는 역방향 의존이 생기는 걸
  AI가 스스로 발견해 설계를 바로잡음(URL은 둘 다 `/api/me/...`로 자연스럽게 겹침)
- **새 개념 학습**: N+1 문제(구매 10개 조회 시 "물어보는 횟수"를 1번→10번→21번으로 단계별로 직접 계산해서
  도달, 중간에 "목록 전체를 한 번에 가져오는 건 몇 번?"이라는 헷갈림을 힌트로 정정) + `JOIN FETCH`(SQL
  JOIN을 학생/점수 표 비유로 먼저 설명 후 적용) + "존재 확인 코드가 없으면 '없는 유저'와 '구매 0개인 유저'를
  서버가 구분 못 해서 404가 아니라 **200+빈배열**이 나온다"(이 결론에 도달하기까지 404→401→409 순으로
  여러 번 빗나갔고, 매번 "지금까지 같이 확인한 사실로 다시 생각해보면?" 식으로 되돌려 결국 스스로 도달).
  **[[feedback_explanation_simplicity]] 메모리 신규 저장**: 설계 질문을 "엔드포인트"/"조회" 같은 용어로
  먼저 던져서 도윤이 막막해함 → 이후 쉬운 비유/구체적 예시를 먼저 주고 용어를 뒤에 붙이는 방식으로 수정
- **빈칸 과제**: `EpisodePurchaseRepository`의 새 쿼리 `ORDER BY p.purchasedAt ___`에서 ASC/DESC 선택 —
  "오름차순=ASC"는 알았지만 "최신이 위로 오려면 어느 쪽?"에서 막혀, 오늘 날짜와 어제 날짜 중 뭐가 "더 큰
  값"인지부터 되짚어서 DESC를 직접 도출(2~3등급)
- **구현**: `PurchaseHistoryResponse`(record, webtoonId/webtoonTitle/episodeId/episodeNumber/episodeTitle/
  purchasedAt/currentlyPublic), `EpisodePurchaseQueryService`, `MePurchaseController`
  (`GET /api/me/purchases`). 테스트 `MePurchaseControllerIntegrationTest` 4개(최신순+필드, 무료 전환 시
  배지, 내역 없음, 비회원 401) AI가 작성. 전체 `./gradlew test` **137개 BUILD SUCCESSFUL**
- **독립 과제 완료(2등급)**: "존재하지 않는 userId로 요청하면?" 예측(처음엔 404→401→409로 틀렸으나 위
  N+1/JOIN FETCH 학습 흐름에서 결국 "예외 없음→200+[]"를 스스로 도출)을 테스트 코드로 직접 작성해 검증.
  작성 중 실수 3개를 전부 스스로/힌트로 고침: ① `throw Exception`(컴파일 에러, `throws` 오타)
  ② 테스트 목적과 반대로 `newUser()`로 실제 유저를 만들어버림(참고 테스트의 `Long.MAX_VALUE` 패턴을 못 봄)
  ③ `ink` 엔드포인트와 `isNotFound()`를 복붙한 채 안 고침. 전체 `./gradlew test` **138개 BUILD SUCCESSFUL**
- **프론트엔드**: Header의 닉네임을 드롭다운으로 교체(`마이페이지`/`로그아웃`, 기존 인라인 로그아웃 버튼
  제거 — 도윤이 직접 요청한 구조), 신규 `pages/MyPage.tsx`/`.css`(구매 내역 섹션, 빈 상태 🛒+안내문구,
  "무료 공개됨" 배지), `api/purchases.ts`. 구현 중 실제로 버그 하나 발견·수정: 화면에 "2화. 2화. 새로운
  기회"처럼 번호가 중복 표시됨 — 백엔드 `episodeTitle`에 이미 "2화."가 포함돼 있는데 프론트에서
  `{episodeNumber}화. `을 또 붙여서였음, 다른 화면들처럼 번호를 따로 안 붙이는 방식으로 통일
- **브라우저 검증 완료**: 테스트 데이터(작품 1510, 리더 id=99) 재사용해 Header 드롭다운/구매 내역 목록
  (필드 정확)/빈 상태/"무료 공개됨" 배지 전부 스크린샷으로 확인, 콘솔 에러 0건(기존에 있던 mock webtoon id
  불일치발 404 2~3건은 이번 작업과 무관). `npx tsc --noEmit` 에러 0, `oxlint` 기존 경고 2개만(신규 없음)
- **커밋 2개**: 백엔드(`762b096`), 프론트(`74d63d5`)
- 다음 순서:
  1. `JwtTokenProviderTest`의 tampered 토큰 테스트 불안정성 — 재현되면 원인 파고들기 (2026-12-01부터 보류 중)
     **→ 2026-12-11에 재현·해결 완료** (아래 "2026-12-11 세션 결과" 참고)
  2. flush 실험(SQL 로그로 INSERT/UPDATE 순서 확인) — 로컬 PostgreSQL 서비스는 이번에 켬, 다음 세션에 바로 가능
  3. 복습 후보: "null 체크 + 날짜 비교 방향"이 결합된 조건문 (2026-12-06부터 2등급, 재확인 필요)
  4. Phase 2 다음 항목 검토 (잉크 구매/예약 공개/구매내역까지 끝났으면 Phase 3 세계관 도감 쪽 요구사항
     분석을 시작할 수도 있음 — 도윤과 상의) **→ 2026-12-11에 Phase 3(세계관 도감 - 등장인물) 착수** (아래 참고)

## 2026-12-11 세션 결과 (Phase 3 착수 — 세계관 도감 "등장인물" 기능, 커밋 aca366b/ad3811a)
- **요구사항 분석 완료 (도윤이 Socratic 질문에 단계별로 답하며 결정)**: 범위를 등장인물 목록+상세정보로
  한정(지도/사건기록은 나중). 상세 필드 4개: 이름/설명/특징/처음등장한 회차. 필요성은 "화수가 쌓이면서
  독자가 인물을 까먹는 걸 막아주는 리마인더"(도윤이 직접 설명). 접근: **로그인 회원만**, **독자가 읽은
  회차까지만**(스포일러 방지) — 그런데 "완독할 때마다 자동으로 바로 공개되면 재미가 떨어진다"는 지적을
  도윤이 스스로 제기(이유: ①매화 자동 노출이라 특별함이 없음 ②독자가 아무것도 안 해도 열리니 성취감이
  없음, 둘 다 해당)
- **설계 결정**: 세 가지 대안(①카드를 직접 눌러야 수집되는 방식 ②몇 화 단위로 묶어서 공개 ③자동 공개+
  배지만) 중 **①로 확정** — 완독하면 "자격"만 생기고, 목록에선 "???"로만 보이다가 독자가 카드를 직접
  눌러야(`collect`) 진짜 내용이 열림. "자격 없는 인물은 목록에 아예 안 보여야 한다"는 것도 도윤이 먼저
  정확히 짚음. GET으로 "조회+수집"을 한번에 처리하려던 걸, "GET은 서버 상태를 바꾸면 안 된다"는 원칙을
  스스로 떠올려 POST로 분리하기로 직접 정정(힌트 후). 자격 없는/존재하지 않는 인물에 404(403이면 "존재는
  하는데 권한 없음"이라 존재 자체가 새어나가서 — DRAFT 회차 때와 같은 이유, 도윤이 직접 재설명). 중복
  수집 요청은 에러 없이 조용히 성공 처리(구매 멱등과 동일 패턴, 도윤이 직접 이어서 결정)
- **테이블**: `characters`(webtoon_id FK, name, description, feature, **first_episode_id는 FK로 참조**
  — "완독 여부 확인은 `episode_read_history`가 episode_id로 기록하니, Character도 숫자(회차번호) 대신
  id를 저장해야 한번에 비교 가능"이라는 이유를 도윤이 구체적 예시(세진/2화/id=1255)로 직접 추론해서 이해).
  `character_discoveries`(user_id, character_id, discovered_at, `UNIQUE(user_id, character_id)`) — 중복
  수집 방지 이유와 UNIQUE 컬럼 조합도 구매/완독 기록 패턴을 스스로 연결해서 직접 도출
- **API 3개**: `POST /api/admin/webtoons/{id}/characters`(등록, 회차는 내부 id 대신 `firstEpisodeNumber`로
  받아서 서버가 조회 — 관리자 편의), `GET /api/webtoons/{id}/characters`(독자용 목록), `POST
  .../characters/{id}/collect`(수집)
- **구현 전 아키텍처 이슈 발견·수정**: "완독 여부"(`EpisodeReadHistory`)가 `mission` 패키지에 있어서,
  Character 기능(`webtoon` 패키지)이 이걸 참조하면 `mission`↔`webtoon` 순환 의존이 생기는 걸 발견 →
  `EpisodeReadHistory`/`EpisodeReadHistoryRepository`를 `webtoon` 패키지로 이동(테이블명은 그대로,
  `MissionService` import만 수정). 도윤에게 "한쪽 방향으로만 의존이 흐르게 하는 게 좋다"는 원칙을
  쉬운 비유로 재설명 후 본인 말로 요약시킴(2등급 — 원칙 자체는 이해, "왜 이 경우에 적용되는지"는 설명 들음)
- **엔티티 네이밍 이슈**: 처음 `Character`로 만들었다가 `java.lang.Character`(자바 기본 클래스)와
  이름이 겹쳐서 `StoryCharacter`로 바로 수정(컴파일은 되지만 혼란을 주는 네이밍이라 교체)
- **독립 과제(`CharacterQueryService`의 `isEligible()`/`toResponse()`, 2등급 — 힌트로 해결, 여러 번
  시도)**: `isEligible()`은 처음 `findById(userId)`로 작성(리포지토리의 "자기 자신 id"와 "userId 필드"를
  혼동) → "findById의 id가 정확히 뭘 찾는 거냐" 힌트 후 `existsByUserIdAndEpisodeId`로 직접 수정, 이후
  `return` 누락도 "항상 true면 규칙이 깨지지 않냐"는 힌트로 스스로 고침. `toResponse()`는 레코드 필드
  순서/타입을 두 번에 걸쳐 수정(첫 시도: id 자리에 userId를 넣음, description/feature 양쪽에 getDescription()
  중복, firstEpisodeNumber 자리에 Episode 객체 자체를 넣음, else 분기 없음 → 필드 하나씩 짚어주는 힌트
  후 1차 수정했으나 `getFirstEpisode().getId()`를 그대로 씀(DB 고유id, 회차번호 아님 — Character 설계
  때 배운 FK 구분을 거꾸로 다시 헷갈림) → 힌트로 `getEpisodeNumber()`로 교체, else 분기까지 추가해서
  완성). 컴파일 성공
- **테스트**: 전체 138개 중 137개 통과, 1개(`JwtTokenProviderTest`의 tampered 토큰 테스트) 실패 —
  2026-12-01부터 "재현되면 원인 파고들기"로 보류해뒀던 바로 그 플레이키 테스트가 재현됨(Character 기능과
  무관, 새 기능 자체 테스트는 아직 없음 — 다음 세션 과제)
- **디버깅 훈련 완료(2026-12-02 합의 방식대로 — 에러만 먼저 보여주고 원인 설명 전 추론 유도)**: 실패
  메시지(`Expecting value to be false but was true`)와 테스트 코드(마지막 한 글자만 바꿔서 위조)를 보여주고
  "왜 가끔 통과하냐"를 질문 → 처음엔 "모르겠다" → Base64 인코딩(6비트/문자, 3바이트 단위 인코딩이라
  마지막 글자가 자투리 비트를 가질 수 있다는 것) 설명 후 "맨 끝 대신 중간 글자를 바꾸면 되지 않냐"를
  스스로 도출(2등급 — 개념 설명 후 응용은 혼자 성공). 수정(중간 인덱스 문자를 뒤집는 방식)하고 5회 연속
  실행 + 전체 재실행으로 재발 확인, 전체 138개 BUILD SUCCESSFUL 확인
- **커밋 2개 + push 완료**: `aca366b`(Character 도감 기능 + `EpisodeReadHistory` 패키지 이동),
  `ad3811a`(JWT flaky 테스트 수정)
- `codex.note`(2026-12-09 추가분) 확인: 도윤이 Claude Code(구현/학습)와 Codex(리뷰/검증)를 병행하기로
  결정 — [[feedback_codex_collaboration]] 메모리로 저장함. 핵심 기능(인증/구매/트랜잭션급)은 Codex에게
  별도 리뷰를 맡길 수 있음, 단순 UI는 생략
- 다음 순서:
  1. Character 기능 통합 테스트 작성(`AdminCharacterControllerIntegrationTest`, `CharacterControllerIntegrationTest`
     — 등록/목록(자격없음 숨김·미수집 ???·수집됨 전체공개)/수집(멱등·404 두 종류)/비회원 401 등)
  2. 관리자용 인물 수정/삭제 API가 필요한지 결정(지금은 등록만 있음)
  3. 프론트 연동(도감 화면, "???" 카드 UI, 수집 버튼)은 범위 밖 — 필요 시점에 별도 요구사항 분석
  4. flush 실험(SQL 로그로 INSERT/UPDATE 순서 확인) — 계속 보류 중 (2026-12-05부터)
  5. 복습 후보: "null 체크 + 날짜 비교 방향"이 결합된 조건문 (2026-12-06부터 2등급, 재확인 필요)

## 2026-11-28 세션 결과 (지난 기록)
- 구현(컴파일만 성공, **테스트 미실행** — 작업 셸에 `DB_PASSWORD` 없음): 독자용 회차 이미지 조회 API
  `GET /api/webtoons/{webtoonId}/episodes/{episodeId}/images`(순서 목록), `.../images/{order}`(파일).
  `EpisodeImageQueryService`(두 API가 같은 `checkReadable` 사용), 테스트 `EpisodeImageViewIntegrationTest` 8개.
  도윤이 결정: A안(요청마다 권한 검사, 프론트는 헤더로 받아오기), 두 API 모두 검사, DRAFT 404 / 비회원 401 /
  PREVIEW 미구매 403. AI 제안 후 승인: PUBLIC 1화만 비회원 허용, 파일 없으면 404 + 에러 로그, 관리자 특별 처리 없음.
  코드 설명·이해도 퀴즈는 아직 안 함. 프론트 뷰어 연결도 안 함
- 다음 순서:
  1. 빈칸 과제 1단계 — `AdminEpisodeControllerIntegrationTest`의 실패 테스트 3개용 `newImage(Episode)` 헬퍼
     (`episode`/`order`/`path` 빈칸 3개 + 테스트에서 호출하는 한 줄). 문제까지 냈고 답은 아직. 완성 코드 주지 말 것
  2. `./gradlew test` 전체 실행해 결과 확인
  3. **의심 문제 확인(미재현, 코드 리딩 추정)**: `SecurityConfig`가 `/error`를 열지 않아 실제 서버에서는
     `ResponseStatusException`의 403/404/409가 401로 바뀔 수 있음 (MockMvc는 에러 디스패치를 안 해서 못 잡음).
     도윤의 예측은 "MockMvc 404, 실제 서버 401", 이유 설명은 아직. 실제 서버로 확인 후 설계 승인받고 수정
  4. 이미지 업로드·조회 API 코드 설명(한 클래스씩), `uploads/`를 `.gitignore`에 추가할지 결정
- 보류 목록: `refresh()`에서 `revoke()`를 만료 검사 위로 옮겼을 때의 재시도 흐름 (첫 호출 경로는 5/5,
  "롤백 → 폐기 안 됨"까지 맞힘, 그 다음 두 번째 호출에서 막힘)

## 다음에 할 일 (다음 세션 시작 시 복습 퀴즈부터)
- ~~최우선 1 (상태 전환 테스트 3개 FAIL 독립 과제)~~ **→ 2026-11-30 완료** (위 "2026-11-30 세션 결과" 참고)
- ~~최우선 1 (미션 기능 코드 설명 재개)~~ **→ 2026-12-01 완료** (위 "2026-12-01 세션 결과" 참고)
- ~~최우선 1 (미션 기능 통합 테스트 작성)~~ **→ 2026-12-01 완료** (위 "2026-12-01 세션 결과" 참고,
  `MissionServiceTest` 6개, 전체 116개 BUILD SUCCESSFUL)
- ~~최우선 1 (Phase 2 — 미리보기 잉크 구매 흐름)~~ **→ 2026-12-02 완료** (위 "2026-12-02 세션 결과" 참고,
  요구사항 분석 → 설계 → 구현(핵심 조각 도윤 작성) → 테스트 6개, 전체 122개 BUILD SUCCESSFUL)
- **최우선 1 (이어서)**: 프론트 연동(구매 모달) 또는 Phase 2 남은 항목(예약 무료 공개) 중 다음 진도
  (위 "2026-12-02 세션 결과"의 "다음 순서" 참고)
- `AuthService.refresh()` / `noRollbackFor` 범위 문제 — 2026-11-18(미해결) → 2026-11-22(힌트로 해결, 응용
  보강 필요 2등급) → 2026-11-30(재도전, 다시 2등급, "왜 잘못인가"는 여전히 설명 필요)까지 **총 3번 복습**.
  2026-11-30에 도윤이 "몇 번 복습했으니 다음 걸로 넘어가도 될 듯"이라고 직접 요청 → **더 이상 "최우선"으로
  강제하지 않음**. 다만 "설명은 되지만 응용이 부족한 개념"으로 남아있으니, 나중에 비슷한 트랜잭션/예외 상황이
  나오면 그때 자연스럽게 다시 짚어볼 것 (디버거로 두 입력값을 직접 breakpoint 찍어 단계 실행해보는 방법은
  여전히 유효한 제안으로 남겨둠)
- 복습 퀴즈 후보 (2026-11-17에 다룬 것 중 다시 헷갈릴 만한 부분 위주):
  ① 404 vs 409 구분 — 2026-11-18에 재확인 완료 (4/5, WebtoonService.delete() 쪽 처음엔 빠뜨렸다가 재질문 후 정답)
  ② (위 refresh()/noRollbackFor 항목 참고 — 3번 복습했으나 여전히 "응용 부족" 등급, 강제 보류는 해제함)
  ③ `COALESCE(MAX(e.episodeNumber), 0)`에서 0이 나오는 조건은 "작품이 없음"이 아니라 "**그 작품에 회차가
     아직 없음**"이라는 것 (작품 자체가 없으면 이 쿼리까지 오기 전에 이미 404로 끝남)
  ④ (이전 세션 복습, 재확인됨) `WebtoonService.update()`는 왜 `noRollbackFor` 없이 평범한 `@Transactional`만
     써도 되는지, `ON DELETE RESTRICT`의 의미
- 코드 설명이 아직 안 끝남: **`EpisodeRepositoryTest`(테스트 8개) 설명만 계속 남음** (사용자가 나중에 보기로 함)
- 완료: **관리자용 작품(Webtoon) 쓰기 API** 1~2단계, **회차 등록 API**(3단계 전반부) — 설계 승인 → 구현 →
  테스트 → 코드 설명(클래스 1개씩) → 이해도 퀴즈까지 전부 끝남. 구체적인 내용은 위 "현재 상태" 참고
- 2026-11-21 세션 결과: PATCH 제목 수정 테스트 + 상태 전환 API 완료, 코드 설명 5개 클래스 끝남.
  - 이해도: `AndIdNot`(자기 자신 제외 중복 검사)·400 vs 409 구분·검사 후 저장 순서는 이해함.
    **`@Valid` 역할은 보충 필요**(지우면 `{}` 요청이 400이 아니라 NPE→500이 날 것이라는 점을 틀림,
    코드 리딩 추정이며 실제로 지워서 실행해 확인하진 않음 → 직접 실험 권장)
  - **미완 독립 과제**: "DRAFT→PUBLIC 직행 금지, PREVIEW 필수"로 요구사항이 바뀌면 어디를 고치고 어떤 테스트가
    깨지고 무엇을 추가할지 (2026-11-22에도 사용자가 진도 먼저 나가자고 해서 시도 안 함)
  - ②독자용 조회 API 구현은 2026-11-23(커밋 6e618b1)에 완료, 코드 설명·이해도 퀴즈는 2026-11-24에 완료
    (내용은 위 "현재 상태" 참고)
  - **2026-11-22 세션 결과 — `refresh()`/`noRollbackFor` 정리 (사실상 해결, 응용은 보강 필요)**:
    시간 순서 예시(T1 사용→T2 발급→공격자가 T1 재전송)로 "탈취 의심 호출에선 97번째 줄을 안 지나가고
    87~88번째 줄만 탄다", "노롤백이 없으면 T2 폐기가 롤백되어 T2가 활성으로 남는다"를 본인 말로 정리함.
    처음엔 정상 경로(Rotation)와 탈취 경로를 섞었고 힌트 후에 해결(응용 질문은 힌트 필요, 마지막은 5/5).
    **"설명은 되지만 응용이 부족한 개념"으로 분류** → 다음 세션에 상황을 바꿔 재확인할 것
    (예: 97번째 줄을 만료 검사 위로 옮기면 만료 토큰 재시도가 탈취로 오판되어 전체 로그아웃되는 이유,
    롤백이 일어나는 이유를 Dirty Checking/커밋 시점과 함께 처음부터 설명)
  - **2026-11-22 설계 학습 포인트**: 회차 삭제 설계에서 404(대상 없음)→409(상태 위반) 검사 순서의 이유,
    check-then-act 경쟁 상태와 `@Transactional`의 한계를 학습. 도윤이 직접 결정한 것: 엔드포인트/204,
    실패 케이스(마지막 아님·PUBLIC), "max와 같으면 마지막", 검사 순서, 경쟁 상태는 감수(관리자 1명).
    `EpisodeService.delete()` 코드 설명과 이해도 퀴즈, 독립 과제는 **2026-11-23에 완료** (내용은 위 "현재 상태" 참고)
- 알려진 추정(미검증): 회차 등록 동시성 레이스에서 패자가 409가 아니라 500을 받을 수 있음 (코드 리딩 추정,
  실제 멀티스레드 테스트로 확인 안 함 — `WebtoonService.create()`에도 동일하게 있는 기존 한계)
- 프론트엔드 다음 할 일:
  - 오늘 만든 프론트 코드(`AuthContext`, `HeroBanner`의 타이머 리셋 로직, `index.css`의 퍼센트
    line-height 상속 버그 등)는 아직 사용자에게 설명 안 함 → 다음 세션에 하나씩 설명
  - Google/Kakao OAuth 앱 등록은 사용자가 직접 해야 함 (등록되면 mock 로그인을 실제 리다이렉트로 교체)
  - `WebtoonDetailPage`/`EpisodeViewerPage`를 새 다크 테마에 맞게 톤 통일
  - 백엔드에 독자용 조회 API가 생기면 `src/mock/data.ts`를 실제 API 호출로 교체
- 그 뒤: 이미지 업로드, 뷰어, 접근 권한(비회원 1화까지)
- 알려진 한계/미검증: Access Token은 로그아웃 후에도 최대 1시간 유효, 실제 구글/카카오 서버 호출·브라우저 플로우는 미검증,
  JWT 필터는 보호된 실제 엔드포인트가 없어 통합 검증 못 함

## 프론트엔드 현재 상태 (2026-11-16, 신규 시작)
- `frontend/` — Vite + React + TypeScript, 백엔드와 같은 저장소(모노레포)에 둠
- 완료: 로그인 흐름 뼈대. `src/api/auth.ts`가 백엔드 실제 `LoginResponse` 계약에 맞춰 작성돼 있지만,
  Google/Kakao OAuth 앱을 아직 등록 안 해서(Client ID/Secret 없음) 실제 리다이렉트는 아직 못 함.
  대신 `AuthContext.loginMock(provider)`로 가짜 로그인 → localStorage에 저장 (나중에 실제 Client ID가
  생기면 버튼의 리다이렉트 구성만 교체하면 되도록 설계)
- 완료: 메인 홈페이지 구조 — `MainPage`(로그인 무관, 작품 목록) → `WebtoonDetailPage`(회차 목록, 2화부터
  🔒) → `EpisodeViewerPage`(실제 접근 제한은 여기서 강제 — URL 직접 접근도 막힘). 비회원 1화 자유,
  2화부터 로그인 필요라는 Phase 1 정책을 mock 데이터로 구현/검증함 (`src/mock/data.ts`, 작품 1개 회차 3개)
- 완료: 다크 프리미엄 OTT 스타일 UI — `index.css` 다크 네이비+블루 네온 토큰, `Header`(고정/블러/
  로그인 드롭다운/비활성 검색 아이콘), `HeroBanner`(슬라이드 배열을 받는 범용 캐러셀 — 지금은 작품이
  1개라 자동전환·화살표·인디케이터 없이 단일 배너로만 렌더링, 작품이 늘면 코드 변경 없이 캐러셀 작동),
  `WebtoonCard`(그리드용, 제목 2줄 말줄임)
- 한계/미완료: 실제 커버 이미지 없어 CSS 그라데이션 placeholder만 사용 (히어로 가운데가 다소 휑함).
  `WebtoonDetailPage`/`EpisodeViewerPage`는 아직 옛 라이트톤 인라인 스타일 그대로(이번 스코프 밖).
  Google/Kakao OAuth 앱 등록 안 됨 (사용자가 콘솔에서 직접 해야 함, AI가 대신 못 함)
- 검증 방법: `npm run dev` 후 Playwright로 headless 브라우저 조작 + 스크린샷 확인 (데스크톱/모바일
  뷰포트 둘 다). 실제 사용자 브라우저로 사람이 직접 본 적은 아직 없음

## 코드 구조
- 패키지: `com.mytoon.backend.user.{controller, controller.dto, service, entity, repository}` (계층별 분리)
- `com.mytoon.backend.webtoon.{entity, repository, service, controller, controller.dto}` — 작품(Webtoon)과 회차(Episode, EpisodeStatus)
- `com.mytoon.backend.oauth` — 구글/카카오 등 외부 OAuth2 프로바이더 연동 전담 (user 도메인이 아니라
  최상위 패키지로 분리: OAuth2 클라이언트는 user의 비즈니스 로직이 아니라 외부 API 연동/인프라 성격이라서)
- `com.mytoon.backend.config` — SecurityConfig, RestClientConfig 등 전역 설정
- DB 마이그레이션: `src/main/resources/db/migration` (Flyway)
