# 전체 시스템 구조

포마펫은 보호자가 사용하는 Flutter 앱과 Spring Boot 서버로 구성됩니다. 서버는 MySQL에 관리 정보를 저장하고, 사진 파일은 Cloudflare R2와 연결해 다룹니다. 돌봄 알림은 서버의 발송 대기 목록과 Firebase FCM, 앱의 알림 표시를 거쳐 전달됩니다.

![포마펫 전체 시스템 구조](diagrams/system-architecture.svg)

<details>
<summary>동일한 구조의 Mermaid 도식 보기</summary>

```mermaid
flowchart TB
    U["보호자"] --> APP["Flutter Android 앱"]
    APP --> UI["프로필 · 기록 · 루틴 · 사진 · 지출 · 커뮤니티"]
    AUTH["Google · 카카오 로그인"] -.-> APP
    UI --> API["Spring Boot API · Railway"]
    API --> ACCESS["사용자와 반려동물 접근 확인"]
    ACCESS --> DOMAIN["기록 · 루틴 · 반려로그 · 리포트 · 커뮤니티 처리"]
    DOMAIN --> DB[("MySQL: 기록 · 완료 회차 · 리포트 사본 · 알림 요청")]
    DOMAIN --> MEDIA["사진과 미디어 처리"]
    MEDIA --> R2[("Cloudflare R2: 이미지 파일")]
    DB --> WORKER["알림 발송 작업: 대기 요청 처리와 재시도"]
    WORKER --> FCM["Firebase FCM"]
    FCM --> DISPLAY["앱 알림 표시와 중복 제한"]
    DISPLAY --> APP
    DOMAIN --> SNAP["리포트 사본 응답"]
    SNAP --> PDF["앱에서 한국어 PDF 생성 · 저장 · 공유"]

```

</details>

| 구성 | 담당하는 일 | 다른 구성과 연결되는 지점 |
| --- | --- | --- |
| Flutter 앱 | 정보 입력, 목록과 상세 확인, 알림 표시 | 보호자 조작을 API 요청으로 보내고 결과를 화면에 표시 |
| Google·카카오 로그인 | 앱 로그인 과정의 외부 인증 | 앱의 회원 이용 시작 과정과 연결 |
| Spring Boot API | 요청 검증, 반려동물 접근 확인, 기능 처리 | 데이터 조회·저장 결과를 앱에 반환 |
| MySQL | 사용자·반려동물 관련 관리 정보 저장 | 기록, 루틴 완료 회차, 리포트 사본, 알림 발송 요청을 연결 |
| Cloudflare R2 | 사진 등 미디어 파일 저장 | 서버의 미디어 처리 및 사진 조회와 연결 |
| 알림 발송 작업 | 대기 요청 가져오기, 처리 상태와 재시도 관리 | 저장된 발송 요청과 FCM 전송을 연결 |
| Firebase FCM과 앱 표시 | 기기로 알림 전달, 앱에서 표시 | 앱이 켜진 상태의 반복 표시는 식별자로 제한 |
| 앱의 PDF 처리 | 한국어 PDF 생성·미리보기·저장·공유 | 서버에서 받은 리포트 사본으로 파일 생성 |

이 그림은 사용자 서비스의 주요 구성과 데이터 이동을 설명하는 구조도입니다. DB의 모든 테이블이나 운영 인프라의 모든 구성 요소를 나열한 배포 명세는 아닙니다.

## 저장되는 정보와 사용되는 화면

반려동물 식별 정보는 기록과 루틴, 사진과 리포트가 어느 관리 대상에 속하는지 구분하는 기준입니다. 서버는 요청마다 필요한 접근 권한을 확인한 뒤 해당 반려동물의 자료를 처리합니다. 화면에서 다른 반려동물로 바꾸었다는 사실만으로 서버의 접근 확인이 대체되지는 않습니다.

루틴 완료 회차에는 연결된 반려기록의 번호를 보관합니다. 리포트에는 생성 당시의 기록 내용을 사본으로 보관합니다. 따라서 루틴과 기록의 연결, 리포트와 현재 원본의 비교는 서로 다른 관계로 다뤄집니다.

## 코드에서 확인할 수 있는 연결

| 연결 | 실제 코드 발췌 |
| --- | --- |
| 루틴 완료 회차 → 반려기록 | [routine-record-link.java](../examples/routine-record-link.java) |
| 기록 조회 → 리포트 사본 | [report-create-snapshot.java](../examples/report-create-snapshot.java) |
| 리포트 사본 → 현재 원본 비교 | [report-source-state.java](../examples/report-source-state.java) |
| 반려로그 페이지 → 사진 목록 | [petlog-batch-photos.java](../examples/petlog-batch-photos.java) |
| 게시글 페이지 → 사진·투표 | [community-page-details.java](../examples/community-page-details.java) |
| 알림 대기 요청 → 발송 작업 할당 | [reminder-outbox-claim.java](../examples/reminder-outbox-claim.java) |
| 알림 수신 → 앱 표시 제한 | [foreground-notification.dart](../examples/foreground-notification.dart) |

[기능이 이어지는 순서 보기](feature-flows.md) · [검토 자료 목록](README.md)
