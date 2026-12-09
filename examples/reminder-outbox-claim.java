// 발송 대기 알림의 처리 작업 할당
// 실제 소스의 L46-L63 발췌. 설명: ../docs/code-excerpts.md

    // The worker holds a short transaction across the locking read and lease assignment.
    public Optional<Claim> claim(Instant now) {
        var time = UtcTime.toDatabase(now);
        var leaseUntil = now.plusSeconds(LEASE_SECONDS);
        var rows = jdbc.query("""
                SELECT id,attempts,expires_at FROM reminder_push_outbox
                WHERE status IN ('PENDING','PROCESSING') AND available_at<=? AND expires_at>? AND attempts<?
                ORDER BY available_at,id LIMIT 1 FOR UPDATE SKIP LOCKED
                """, (rs, row) -> new Claim(rs.getLong("id"), UUID.randomUUID().toString(), rs.getInt("attempts") + 1,
                UtcTime.fromDatabase(rs.getObject("expires_at", LocalDateTime.class)), leaseUntil), time, time, MAX_ATTEMPTS);
        return rows.stream().findFirst().map(claim -> {
            jdbc.update("""
                    UPDATE reminder_push_outbox SET status='PROCESSING', attempts=?, available_at=?, claim_token=?
                    WHERE id=?
                    """, claim.attempt(), UtcTime.toDatabase(claim.leaseUntil()), claim.token(), claim.id());
            return claim;
        });
    }
