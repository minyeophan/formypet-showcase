# 실제 코드 발췌와 설명

아래 파일은 원본 소스의 지정된 줄을 그대로 발췌한 자료입니다. 의사코드로 대체하거나 읽기 좋게 보이도록 조건을 다시 작성하지 않았습니다. 파일 위쪽에 설명과 원본 줄 범위를 추가했습니다.

| 공개 파일 | 살펴볼 구현 | 원본 위치 |
| --- | --- | --- |
| [routine-record-link.java](../examples/routine-record-link.java) | 투약 루틴 완료와 반려기록 연결 | `RoutineServiceImpl.java` L90–L138 |
| [report-create-snapshot.java](../examples/report-create-snapshot.java) | 리포트 생성 시점의 기록 사본 보관 | `PetReportService.java` L30–L63 |
| [report-source-state.java](../examples/report-source-state.java) | 리포트 사본과 현재 원본 상태 비교 | `PetReportService.java` L86–L94 |
| [petlog-batch-photos.java](../examples/petlog-batch-photos.java) | 페이지 단위 반려로그 사진 조회 | `PetLogServiceImpl.java` L51–L81 |
| [community-page-details.java](../examples/community-page-details.java) | 커뮤니티 사진과 투표 묶음 조회 | `PostProjectionRepository.java` L148–L177 |
| [reminder-outbox-claim.java](../examples/reminder-outbox-claim.java) | 발송 대기 알림의 처리 작업 할당 | `ReminderPushOutboxCommands.java` L46–L63 |
| [foreground-notification.dart](../examples/foreground-notification.dart) | 앱에서 같은 알림의 반복 표시 제한 | `foreground_notification_service.dart` L48–L94 |

예제는 주변 클래스와 의존 코드를 제외한 **검토용 발췌**이므로 파일 하나만으로 실행하거나 전체 앱을 빌드할 수는 없습니다. 파일별 원본 경로, 고정 버전, 줄 범위와 발췌 본문의 해시는 [출처 목록](../examples/source-manifest.json)에 기록했습니다. 원본 저장소는 비공개이므로 위 링크는 모두 이 공개 저장소의 파일로 연결됩니다.

## 코드에서 읽을 순서

1. **루틴 연결:** 날짜와 회차를 확인한 뒤 `completions.mark`를 호출합니다. 투약 입력이 있고 연결된 기록이 없을 때 `activityRecords.create`와 `completions.linkRecord`가 이어집니다.
2. **리포트 사본:** 기간별 원본 기록을 읽어 집계하고 `PetReportSnapshot`을 만들어 저장합니다. 결과를 다시 열 때에는 저장한 사본을 사용합니다.
3. **현재 원본 비교:** 사본에 기록된 버전과 내용 해시를 현재 원본과 비교해 상태를 구분합니다.
4. **사진 목록:** 현재 페이지의 로그 번호로 사진을 묶어 가져온 뒤 각 로그에 연결합니다. 커뮤니티도 사진과 투표를 게시글별로 연결합니다.
5. **알림:** 서버는 잠금 조회와 처리 식별자로 발송 작업을 할당하고, 앱은 알림 식별자와 표시 이력으로 반복 표시를 줄입니다.

## 확인 범위

이 자료는 2026년 12월 9일 확인한 소스 버전의 동작 조건을 설명합니다. 이 문서를 작성하면서 앱의 전체 자동 테스트나 운영 기기의 동작 시험을 새로 실행한 것은 아닙니다. 화면에서 이어서 확인할 항목은 [확인 시나리오](review-scenarios.md)에 정리했습니다.

공개 파일에는 운영 설정 파일, 접근 키, 서명 파일, 데이터베이스 접속 정보, 실제 회원 데이터가 포함되지 않습니다.
