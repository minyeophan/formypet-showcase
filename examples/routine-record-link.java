// 투약 루틴 완료와 반려기록 연결
// 실제 소스의 L90-L138 발췌. 설명: ../docs/code-excerpts.md

    @Override @Transactional
    public RoutineCompletionResponse markCompletion(Long actorId, Long petId, Long routineId, LocalDate date,
                                                     RoutineCompletionRequest request, String clientMode) {
        Pet pet = findOwnedPet(actorId, petId);
        requireSupportedClient(pet, clientMode);
        var routine = requireRoutine(pet.getId(), routineId);
        if (routine.isDeleted()) throw new ApiException(HttpStatus.CONFLICT, "routine-history", "Routine history",
                "삭제된 루틴 이력은 조회만 할 수 있어요.", "DELETED_ROUTINE_READ_ONLY");
        if (date.isAfter(LocalDate.now(notificationProperties.timezone()))) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "routine-completion", "Routine completion",
                    "미래 루틴은 미리 완료할 수 없어요.", "FUTURE_ROUTINE_COMPLETION_NOT_ALLOWED");
        }
        LocalDate effectiveDate = transitions.effectiveDate(pet.getUser().getId());
        LocalTime scheduledTime = null;
        if (effectiveDate != null && !date.isBefore(effectiveDate)) {
            try { scheduledTime = LocalTime.parse(request.scheduledTime()); }
            catch (RuntimeException invalid) { throw new InvalidInputException("회차 시간을 선택해 주세요.", "ROUTINE_TIME_REQUIRED"); }
            if (!routine.getTimes().contains(scheduledTime.toString()))
                throw new InvalidInputException("현재 루틴에 등록된 시간만 완료할 수 있어요.", "INVALID_ROUTINE_TIME");
        } else if (request.scheduledTime() != null) {
            throw new InvalidInputException("이 날짜는 하루 단위 완료만 지원해요.", "LEGACY_ROUTINE_TIME_NOT_ALLOWED");
        }
        String status = RoutineCompletion.normalizeStatus(request.status());
        var medication = request.medication();
        if (medication != null && (!"COMPLETED".equals(status) || !"medicine".equals(routine.getTypeId()))) {
            throw new InvalidInputException("투약 루틴 완료에서만 투약 기록을 저장할 수 있어요.", "INVALID_ROUTINE_MEDICATION");
        }
        if (medication != null && !routine.isScheduledOn(date)) {
            throw new InvalidInputException("루틴이 예정된 날짜만 기록할 수 있어요.", "INVALID_ROUTINE_DATE");
        }
        var completedAt = "COMPLETED".equals(status) ? UtcTime.toDatabase(Instant.now()) : null;
        completions.mark(routineId, pet.getId(), date, scheduledTime, status, completedAt,
                UtcTime.toDatabase(Instant.now()), UtcTime.toDatabase(Instant.now()));
        if (medication != null && completionResponse(routineId, date, scheduledTime).activityRecordId() == null) {
            var record = activityRecords.create(actorId, petId, new ActivityRecordCreateRequest(
                    "medicine", date, medication.time(), routineId, medication.note(),
                    java.util.Map.of("medicineName", medication.medicineName().trim(), "dosage", medication.dosage().trim())));
            completions.linkRecord(routineId, petId, date, scheduledTime, record.id());
        }
        if ("COMPLETED".equals(status)) {
            List<LocalTime> reminderTimes = scheduledTime == null
                    ? routine.getTimes().stream().map(LocalTime::parse).toList() : List.of(scheduledTime);
            for (LocalTime reminderTime : reminderTimes) {
                notificationService.deletePendingReminders("ROUTINE", routineId,
                        date.atTime(reminderTime));
            }
        }
        return completionResponse(routineId, date, scheduledTime);
    }
