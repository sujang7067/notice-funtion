package com.cote.notice.domain

import spock.lang.Specification
import java.time.LocalDateTime

class NoticeSpec extends Specification {

    def "notice 객체 생성 테스트"() {
        when:
        def notice = Notice.builder()
                .id(1L)
                .title("테스트 제목")
                .content("테스트 내용")
                .author("홍길동")
                .createdAt(LocalDateTime.now())
                .viewCount(0L)
                .build()

        then:
        notice.id == 1L
        notice.title == "테스트 제목"
        notice.author == "홍길동"
    }

    def "viewCount 증가 기능 확인"() {
        given:
        def notice = Notice.builder()
                .viewCount(5L)
                .build()

        when:
        def result = notice.incrementViewCount()

        then:
        result.viewCount == 6L
    }

    def "hasAttachments 메서드 동작 확인"() {
        given:
        def notice = Notice.builder()
                .attachments([])
                .build()

        expect:
        !notice.hasAttachments()
    }
}