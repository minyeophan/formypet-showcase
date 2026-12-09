// 리포트 사본과 현재 원본 상태 비교
// 실제 소스의 L86-L94 발췌. 설명: ../docs/code-excerpts.md

    @Transactional(readOnly=true)
    public ReportSourceResponse source(long actor,long pet,long report,long record) {
        requireAccess(actor,pet);var data=stored(pet,report);var snapshot=data.snapshot();
        var saved=java.util.stream.Stream.concat(snapshot.current().sources().stream(),snapshot.baseline().sources().stream())
                .filter(s->s.recordId()==record).findFirst().orElseThrow(()->error(HttpStatus.NOT_FOUND,"REPORT_SOURCE_NOT_FOUND"));
        var current=sources.current(pet,record,EnumSet.copyOf(snapshot.settings().categories()));
        String state=current.isEmpty()?"DELETED":saved.version()==current.orElseThrow().version() && saved.contentHash().equals(current.orElseThrow().contentHash())?"PRESENT":"CHANGED";
        return new ReportSourceResponse(saved,state,current.orElse(null),data.sourceAuthorLabels().getOrDefault(record,"확인할 수 없는 집사"));
    }
