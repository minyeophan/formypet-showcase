// 리포트 생성 시점의 기록 사본 보관
// 실제 소스의 L30-L63 발췌. 설명: ../docs/code-excerpts.md

    @Transactional(isolation=Isolation.REPEATABLE_READ)
    public PetReportResponse create(long actor,long petId,CreatePetReportRequest request) {
        request.validate();sessions.lockCurrent(actor);
        var operation=reports.operation(actor,request.operationId(),true);
        String hash=codec.fingerprint(petId,request);
        if(operation.isPresent()) {
            var old=operation.orElseThrow();
            if(old.petId()!=petId || !old.hash().equals(hash)) throw error(HttpStatus.CONFLICT,"IDEMPOTENCY_CONFLICT");
            requireAccess(actor,petId);
            if(old.reportId()==null)throw error(HttpStatus.GONE,"REPORT_GONE");
            return stored(petId,old.reportId());
        }
        access.lockCreation(actor,petId);requireAccess(actor,petId);
        var now=clock.instant();var p=aggregator.resolvePeriod(Clock.fixed(now,ZoneOffset.UTC),request.periodDays());
        Set<ReportCategory> selected=EnumSet.copyOf(request.categories());
        var read=sources.rangeWithAuthors(petId,p.baselineFrom(),p.to(),selected);
        var all=read.rows();
        var current=all.stream().filter(r->!r.date().isBefore(p.from())).toList();
        var baseline=all.stream().filter(r->r.date().isBefore(p.from())).toList();
        if(current.isEmpty())throw error(HttpStatus.UNPROCESSABLE_ENTITY,"REPORT_NO_RECORDS");
        for(var cat:selected)if(current.stream().noneMatch(r->aggregator.matches(r,cat)))throw error(HttpStatus.CONFLICT,"REPORT_SELECTION_STALE");
        Appointment appointment=null;
        if(request.careScheduleId()!=null) {
            var schedule=schedules.findByIdAndPetId(request.careScheduleId(),petId).filter(s->s.getCategoryId().equals("hospital")).orElseThrow(()->error(HttpStatus.BAD_REQUEST,"REPORT_INVALID_SCHEDULE"));
            appointment=new Appointment(schedule.getId(),schedule.getVersion(),schedule.getCategoryId(),schedule.getTitle(),schedule.getStartDate(),schedule.getStartTime(),schedule.getEndDate(),schedule.getEndTime(),schedule.isAllDay(),schedule.getPlace(),schedule.getMemo());
        }
        var pet=pets.findById(petId).orElseThrow(()->error(HttpStatus.NOT_FOUND,"REPORT_PET_NOT_FOUND"));
        var result=aggregator.aggregate(current,baseline,selected,p,sources.availability(petId,p.from(),p.to()),sources.availability(petId,p.baselineFrom(),p.baselineTo()));
        long id=reports.begin(actor,petId,request.kind(),now,p.from(),p.to());
        var snapshot=new PetReportSnapshot(id,1,request.kind(),now,"Asia/Seoul",new PetProfile(petId,pet.getName(),pet.getSpecies(),pet.getBirthDate(),pet.getBirthDate()==null),
                new Settings(request.periodDays(),request.sortedCategories(),CreatePetReportRequest.text(request.visitReason()),CreatePetReportRequest.text(request.questions()),request.careScheduleId()),appointment,result.current(),result.baseline(),result.comparisons());
        reports.complete(id,codec.encode(snapshot),actor,petId,request.operationId(),hash,now,read.authorIds());
        return stored(petId,id);
    }
