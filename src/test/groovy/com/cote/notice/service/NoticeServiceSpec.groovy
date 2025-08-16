package com.cote.notice.service

import com.cote.notice.domain.Notice
import com.cote.notice.sdo.NoticeCdo
import com.cote.notice.sdo.NoticeQdo
import com.cote.notice.sdo.NoticeUdo
import com.cote.notice.store.jpa.NoticeStore
import spock.lang.Specification

class NoticeServiceSpec extends Specification {
    
    NoticeStore mockStore = Mock()
    NoticeService service = new NoticeService(mockStore)

    def "registry 메서드 테스트"() {
        given:
        def cdo = new NoticeCdo("제목", "내용", null, null, "작성자")
        mockStore.save(_ as Notice) >> Notice.sample()

        when:
        def response = service.registry(cdo, [])

        then:
        response.title == "공지사항"
    }

    def "modify 테스트"() {
        given:
        def udo = new NoticeUdo("새제목", "새내용", null, null, "작성자")
        mockStore.findById(1L) >> Notice.sample()
        mockStore.save(_ as Notice) >> Notice.sample()

        when:
        def result = service.modify(1L, udo, [])

        then:
        result != null
        1 * mockStore.findById(1L)
    }

    def "findById 조회수 증가 확인"() {
        given:
        def notice = Notice.sample()
        mockStore.findById(1L) >> notice
        mockStore.save(_ as Notice) >> notice.incrementViewCount()

        when:
        def result = service.findById(1L)

        then:
        result.viewCount == 4L // sample의 viewCount는 3이므로 +1
    }
}
