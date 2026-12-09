![포마펫 — 반려동물과의 매일을 더 편안하게](docs/images/readme/hero.png)

# 포마펫 (For My Pet)

반려동물과의 매일을 더 편안하게.

포마펫은 반려동물의 일상 기록, 루틴과 일정, 지출 관리, 보호자 커뮤니티를 한곳에 모은 Android 서비스입니다.

[개인정보처리방침](https://formypet-explain.netlify.app/) / [계정 삭제 안내](https://formypet-explain.netlify.app/delete-account/) / [문의](mailto:hanminyeop.dev@gmail.com)

## 개발 내용

포마펫을 개발하면서 다룬 기능과 주요 코드를 정리했습니다. 전체 소스는 비공개로 관리하고 있으며, 이곳에서는 기능별 설명과 코드 일부를 볼 수 있습니다.

- [개발 내용 정리](docs/README.md)
- [루틴·기록·리포트가 연결되는 과정](docs/feature-flows.md)
- [주요 코드 발췌](docs/code-excerpts.md)
- [기능별 점검 항목](docs/review-scenarios.md)

## 서비스 현황

| 항목 | 내용 |
| --- | --- |
| 운영 시작 | 2026년 10월 |
| 제공 플랫폼 | Android |
| 공개 앱 | [Google Play에서 확인](https://play.google.com/store/apps/details?id=com.formypet.frontend) |
| 운영 환경 | Railway / MySQL / Cloudflare R2 |
| 정리한 날짜 | 2026.12.9. |

## 주요 기능

| 기능 | 소개 |
| --- | --- |
| 반려동물 프로필 | 반려동물의 기본 정보와 사진을 등록하고 관리합니다. |
| 일상 기록 | 식사, 음수, 배변, 산책, 투약, 체중, 진료, 일기 등 반려생활을 기록합니다. |
| 반려로그 영상 제작 | 반려로그에 남긴 사진을 골라 추억 영상으로 만들고, 미리보기 후 저장하거나 공유합니다. |
| 반려리포트 | 최근 7일·30일의 생활 기록으로 요약과 병원 방문 준비 자료를 만들고, 생성 이력과 PDF를 확인합니다. |
| 루틴과 일정 | 반복되는 돌봄 루틴과 일정을 관리하고 완료 여부를 확인합니다. |
| 지출 관리 | 지출 내역과 월 예산을 관리하고, 달력과 요약 화면에서 내역을 확인합니다. |
| 커뮤니티 | 게시글, 사진, 댓글, 답글, 좋아요, 투표로 다른 보호자들과 소통합니다. |
| 계정과 고객지원 | Google·카카오 로그인, 프로필 관리, 문의 접수와 회원 탈퇴를 지원합니다. |

개발 문서는 소스 기준으로 정리했습니다. 스토어에 배포된 앱은 업데이트 시점에 따라 일부 내용이 다를 수 있습니다.

### 반려로그로 만드는 추억 영상

반려로그의 공유 버튼에서 **영상 만들기**를 선택하고 사진을 고르면 추억 영상을 만들 수 있습니다. 완성된 영상은 미리보기 후 기기에 저장하거나 다른 앱으로 공유합니다.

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

### 앱

<p>
  <img src="docs/images/stack/flutter.svg" alt="Flutter" width="120" height="136">
  <img src="docs/images/stack/dart.svg" alt="Dart" width="120" height="136">
</p>

### 서버

<p>
  <img src="docs/images/stack/java.svg" alt="Java 21" width="120" height="136">
  <img src="docs/images/stack/spring.svg" alt="Spring Boot" width="120" height="136">
  <img src="docs/images/stack/mysql.svg" alt="MySQL" width="120" height="136">
</p>

### 운영 환경

<p>
  <img src="docs/images/stack/railway.svg" alt="Railway" width="120" height="136">
  <img src="docs/images/stack/cloudflare.svg" alt="Cloudflare R2" width="120" height="136">
  <img src="docs/images/stack/firebase.svg" alt="Firebase FCM" width="120" height="136">
  <img src="docs/images/stack/netlify.svg" alt="Netlify" width="120" height="136">
  <img src="docs/images/stack/githubactions.svg" alt="GitHub Actions" width="120" height="136">
</p>

### 모니터링

<p>
  <img src="docs/images/stack/grafana.svg" alt="Grafana" width="120" height="136">
  <img src="docs/images/stack/prometheus.svg" alt="Prometheus" width="120" height="136">
</p>
