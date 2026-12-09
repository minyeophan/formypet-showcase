# 주요 코드 발췌

기능을 설명할 때 함께 볼 수 있도록 원본 소스에서 관련 메서드를 뽑았습니다. 각 파일 위쪽에 원본의 줄 범위를 적었습니다.

| 파일 | 내용 | 원본 위치 |
| --- | --- | --- |
| [routine-record-link.java](../examples/routine-record-link.java) | 투약 루틴 완료와 반려기록 연결 | `RoutineServiceImpl.java` L90–L138 |
| [report-create-snapshot.java](../examples/report-create-snapshot.java) | 리포트 생성 시점의 기록 사본 보관 | `PetReportService.java` L30–L63 |
| [report-source-state.java](../examples/report-source-state.java) | 리포트 사본과 현재 원본 상태 비교 | `PetReportService.java` L86–L94 |
| [petlog-batch-photos.java](../examples/petlog-batch-photos.java) | 페이지 단위 반려로그 사진 조회 | `PetLogServiceImpl.java` L51–L81 |
| [community-page-details.java](../examples/community-page-details.java) | 커뮤니티 사진과 투표 묶음 조회 | `PostProjectionRepository.java` L148–L177 |
| [reminder-outbox-claim.java](../examples/reminder-outbox-claim.java) | 발송 대기 알림의 처리 작업 할당 | `ReminderPushOutboxCommands.java` L46–L63 |
| [foreground-notification.dart](../examples/foreground-notification.dart) | 앱에서 같은 알림의 반복 표시 제한 | `foreground_notification_service.dart` L48–L94 |

메서드 일부만 담은 파일이므로 실행하려면 원본 클래스와 의존 코드가 필요합니다. 원본 경로와 버전, 발췌 부분의 해시는 [source-manifest.json](../examples/source-manifest.json)에 기록했습니다.

## 1. 투약 루틴과 반려기록

`routine-record-link.java`에서는 요청한 날짜와 회차를 확인한 뒤 완료 상태를 저장합니다. 투약 내용이 함께 들어왔고 아직 연결된 기록이 없으면 반려기록을 만들고, 그 번호를 완료 회차에 남깁니다. 완료된 회차의 대기 알림을 정리하는 부분도 같은 메서드에 있습니다.

## 2. 리포트 사본과 원본 비교

`report-create-snapshot.java`는 기간에 맞는 기록을 조회하고 집계한 뒤 `PetReportSnapshot`으로 저장하는 부분입니다. 결과를 다시 볼 때에는 이 사본을 사용합니다.

`report-source-state.java`에서는 사본에 담긴 기록과 현재 원본의 버전·내용을 비교합니다. 원본이 없으면 삭제, 같은 내용이면 유지, 바뀌었으면 변경 상태로 구분합니다.

## 3. 반려로그와 커뮤니티의 묶음 조회

`petlog-batch-photos.java`는 현재 페이지에 표시할 로그 번호로 사진을 묶어 가져옵니다. 사진이 없는 기록에는 빈 목록을 넣고, 다음 페이지를 조회할 정보도 함께 반환합니다.

`community-page-details.java`도 게시글 번호를 먼저 모은 뒤 사진과 투표를 조회합니다. 사진 순서는 유지하고, 조회한 자료를 해당 게시글에 연결하도록 했습니다.

## 4. 서버 알림과 앱 표시

`reminder-outbox-claim.java`는 발송 대기 목록에서 처리할 요청을 가져오는 부분입니다. 잠금 조회로 요청을 고르고 처리 식별자와 작업 기한을 기록합니다.

`foreground-notification.dart`는 앱이 켜진 상태에서 알림을 보여주는 메서드입니다. 같은 알림 식별자가 다시 들어오면 표시를 건너뛰고, 표시 중 오류가 나면 등록한 식별자를 되돌립니다.

[기능 연동 과정](feature-flows.md) · [기능별 점검 항목](review-scenarios.md)
