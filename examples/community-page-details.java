// 커뮤니티 사진과 투표 묶음 조회
// 실제 소스의 L148-L177 발췌. 설명: ../docs/code-excerpts.md

    private record PageDetails(Map<Long, List<String>> media, Map<Long, PostResponse.PollResponse> polls) {}

    private PageDetails loadPageDetails(List<Map<String, Object>> pageRows, Long viewer) {
        if (pageRows.isEmpty()) return new PageDetails(Map.of(), Map.of());
        List<Long> postIds = pageRows.stream().map(this::postId).toList();
        String placeholders = String.join(",", Collections.nCopies(postIds.size(), "?"));
        return new PageDetails(loadPageMedia(placeholders, postIds), loadPagePolls(placeholders, postIds, viewer));
    }

    private PostResponse toPostResponse(Map<String, Object> row, PageDetails details) {
        long postId = postId(row);
        return assemblePostResponse(row, details.media().getOrDefault(postId, List.of()), details.polls().get(postId));
    }

    private Map<Long, List<String>> loadPageMedia(String placeholders, List<Long> postIds) {
        String sql = """
                SELECT pm.post_id, mr.id AS media_id
                FROM post_media pm
                JOIN media_resources mr ON mr.id = pm.media_id
                WHERE pm.post_id IN (%s)
                ORDER BY pm.post_id, pm.sort_order ASC
                """.formatted(placeholders);
        Map<Long, List<String>> media = new HashMap<>();
        jdbcTemplate.query(sql, rs -> {
            long postId = rs.getLong("post_id");
            media.computeIfAbsent(postId, ignored -> new ArrayList<>())
                    .add("/api/v1/public/media/" + rs.getLong("media_id"));
        }, postIds.toArray());
        return media;
    }
