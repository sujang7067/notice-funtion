package com.cote.notice

import com.cote.notice.domain.Notice
import com.cote.notice.service.NoticeService
import com.cote.notice.sdo.NoticeCdo
import com.cote.notice.sdo.NoticeQdo
import com.cote.notice.sdo.NoticeUdo
import com.cote.notice.store.jpa.NoticeStore
import spock.lang.Specification

class NoticeApiIntegrationSpec extends Specification {

    def noticeStore = Mock(NoticeStore)
    def noticeService = new NoticeService(noticeStore)

    def "공지사항을 등록할 수 있다"() {
        given:
        noticeStore.save(_ as Notice) >> Notice.sample()

        when:
        def result = noticeService.registry(NoticeCdo.sample(), [])

        then:
        result != null
    }

    def "공지사항을 조회할 수 있다"() {
        given:
        def notice = Notice.sample()
        noticeStore.findById(1L) >> notice
        noticeStore.save(_ as Notice) >> notice.incrementViewCount()

        when:
        def result = noticeService.findById(1L)

        then:
        result != null
    }

    def "공지사항을 수정할 수 있다"() {
        given:
        noticeStore.findById(1L) >> Notice.sample()
        noticeStore.save(_ as Notice) >> Notice.sample()

        when:
        def result = noticeService.modify(1L, NoticeUdo.sample(), [])

        then:
        result != null
    }

    def "공지사항을 삭제할 수 있다"() {
        when:
        noticeService.delete(1L)

        then:
        1 * noticeStore.deleteById(1L)
    }
}