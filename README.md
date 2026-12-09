![포마펫 — 반려동물과의 매일을 더 편안하게](docs/images/readme/hero.png)

# 포마펫 (For My Pet)

반려동물과의 매일을 더 편안하게.

포마펫은 반려동물의 일상 기록, 루틴과 일정, 지출 관리, 보호자 커뮤니티를 한곳에 모은 Android 서비스입니다.

[개인정보처리방침](https://formypet-explain.netlify.app/) / [계정 삭제 안내](https://formypet-explain.netlify.app/delete-account/) / [문의](mailto:hanminyeop.dev@gmail.com)

## 프로젝트 검토 자료

전체 소스코드는 비공개로 관리하며, 이 저장소에는 실제 코드 발췌·시스템 구조도·기능 연동 설명과 화면 자료를 공개합니다.

| 확인할 내용 | 바로가기 |
| --- | --- |
| 자료를 읽는 순서 | [프로젝트 검토 자료 안내](docs/README.md) |
| 앱·서버·DB·사진 저장소·알림의 관계 | [전체 시스템 구조도](docs/system-architecture.md) |
| 투약 완료부터 기록, 리포트와 PDF까지 | [기능 연동 과정](docs/feature-flows.md) |
| 실제 구현의 핵심 코드 7개 | [코드 발췌와 설명](docs/code-excerpts.md) |
| 화면에서 따라가며 확인할 항목 | [확인 시나리오](docs/review-scenarios.md) |

![전체 시스템 구조도](docs/diagrams/system-architecture.svg)

## 서비스 현황

| 항목 | 내용 |
| --- | --- |
| 운영 시작 | 2026년 10월 |
| 제공 플랫폼 | Android |
| 공개 앱 | [Google Play에서 확인](https://play.google.com/store/apps/details?id=com.formypet.frontend) |
| 운영 환경 | Railway / MySQL / Cloudflare R2 |
| 문서 기준일 | 2026-12-09 · 코드 구현 설명은 스토어 배포 버전과 구분 |

## 주요 기능

| 기능 | 소개 |
| --- | --- |
| 반려동물 프로필 | 반려동물의 기본 정보와 사진을 등록하고 관리합니다. |
| 일상 기록 | 식사, 음수, 배변, 산책, 투약, 체중, 진료, 일기 등 반려생활을 기록합니다. |
| 반려로그 영상 제작 | 반려로그에 남긴 사진을 골라 추억 영상으로 만들고, 미리보기 후 저장하거나 공유합니다. |
| 반려리포트 | 기간별 생활 요약·병원 방문 준비, 생성 이력과 원본 상태 확인, PDF 저장·공유의 구현 내용을 검토 자료에 정리했습니다. |
| 루틴과 일정 | 반복되는 돌봄 루틴과 일정을 관리하고 완료 여부를 확인합니다. |
| 지출 관리 | 지출 내역을 기록하고 달력, 요약, 리포트로 확인합니다. 월 예산을 관리합니다. |
| 커뮤니티 | 게시글, 사진, 댓글, 답글, 좋아요, 투표로 다른 보호자들과 소통합니다. |
| 계정과 고객지원 | Google·카카오 로그인, 프로필 관리, 문의 접수와 회원 탈퇴를 지원합니다. |

### 반려로그로 만드는 추억 영상

반려로그에 쌓인 사진을 영상으로 모아 보세요. 반려로그의 공유 버튼에서 **영상 만들기**를 선택하고, 담고 싶은 사진을 고르면 됩니다. 완성된 영상은 미리보기로 확인한 뒤 기기에 저장하거나 다른 앱으로 공유할 수 있습니다.

## 앱 화면

<p>
  <img src="docs/images/readme/home.png" alt="홈과 반려동물 프로필" width="48%">
  <img src="docs/images/readme/records.png" alt="반려기록" width="48%">
</p>

<p>
  <img src="docs/images/readme/expenses.png" alt="지출 관리" width="48%">
  <img src="docs/images/readme/calendar.png" alt="지출 캘린더" width="48%">
</p>

<p>
  <img src="docs/images/readme/community.png" alt="보호자 커뮤니티" width="48%">
</p>

## 기술 구성

### Frontend

<p>
  <img src="docs/images/stack/flutter.svg" alt="Flutter" width="120" height="136">
  <img src="docs/images/stack/dart.svg" alt="Dart" width="120" height="136">
</p>

### Backend

<p>
  <img src="docs/images/stack/java.svg" alt="Java 21" width="120" height="136">
  <img src="docs/images/stack/spring.svg" alt="Spring Boot" width="120" height="136">
  <img src="docs/images/stack/mysql.svg" alt="MySQL" width="120" height="136">
</p>

### Infrastructure

<p>
  <img src="docs/images/stack/railway.svg" alt="Railway" width="120" height="136">
  <img src="docs/images/stack/cloudflare.svg" alt="Cloudflare R2" width="120" height="136">
  <img src="docs/images/stack/firebase.svg" alt="Firebase FCM" width="120" height="136">
  <img src="docs/images/stack/netlify.svg" alt="Netlify" width="120" height="136">
  <img src="docs/images/stack/githubactions.svg" alt="GitHub Actions" width="120" height="136">
</p>

### Monitoring

<p>
  <img src="docs/images/stack/grafana.svg" alt="Grafana" width="120" height="136">
  <img src="docs/images/stack/prometheus.svg" alt="Prometheus" width="120" height="136">
</p>
