// 페이지 단위 반려로그 사진 조회
// 실제 소스의 L51-L81 발췌. 설명: ../docs/code-excerpts.md

    @Transactional(readOnly = true)
    public PetLogPageResponse list(Long userId, Long petId, Integer year, Integer month, int limit, String cursor) {
        owned(userId, petId);
        if (limit < 1 || limit > 50) throw new IllegalArgumentException("limit은 1~50이어야 합니다.");
        if (year != null && (year < 1 || year > 9998)) throw new IllegalArgumentException("연도를 확인해 주세요.");
        if (month != null && (year == null || month < 1 || month > 12)) throw new IllegalArgumentException("월 조회에는 올바른 연도가 필요합니다.");
        LocalDateTime from = year == null ? null : LocalDate.of(year, month == null ? 1 : month, 1).atStartOfDay();
        LocalDateTime to = year == null ? null : month == null ? from.plusYears(1) : from.plusMonths(1);
        LocalDateTime before = null;
        Long beforeId = null;
        if (cursor != null && !cursor.isBlank()) {
            String decoded;
            try { decoded = new String(java.util.Base64.getUrlDecoder().decode(cursor), java.nio.charset.StandardCharsets.UTF_8); }
            catch (IllegalArgumentException e) { throw new IllegalArgumentException("페이지 커서가 올바르지 않습니다."); }
            String[] parts = decoded.split("\\|", -1);
            if (parts.length != 2) throw new IllegalArgumentException("페이지 커서가 올바르지 않습니다.");
            try { before=LocalDateTime.parse(parts[0]); beforeId=Long.parseLong(parts[1]); }
            catch (RuntimeException e) { throw new IllegalArgumentException("페이지 커서가 올바르지 않습니다."); }
        }
        List<PetLogRow> rows = queries.list(petId, from, to, before, beforeId, limit + 1);
        boolean more = rows.size() > limit;
        List<PetLogRow> visibleRows = more ? rows.subList(0, limit) : rows;
        List<Long> logIds = visibleRows.stream().map(PetLogRow::id).toList();
        Map<Long, List<PetLogPhotoRow>> photosByLog = photos.findByLogIds(logIds);
        List<PetLogResponse> found = visibleRows.stream()
                .map(row -> response(row, photosByLog.getOrDefault(row.id(), List.of())))
                .toList();
        String next=null;
        if(more&&!found.isEmpty()) { PetLogResponse last=found.getLast(); LocalDateTime at=LocalDateTime.of(last.date(),last.time()); next=java.util.Base64.getUrlEncoder().withoutPadding().encodeToString((at+"|"+last.id()).getBytes(java.nio.charset.StandardCharsets.UTF_8)); }
        return new PetLogPageResponse(List.copyOf(found), next, queries.years(petId), queries.hasAny(petId));
    }
