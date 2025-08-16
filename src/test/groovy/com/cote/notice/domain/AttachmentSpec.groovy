package com.cote.notice.domain

import spock.lang.Specification

class AttachmentSpec extends Specification {

    def "첨부파일을 생성할 수 있다"() {
        when:
        def attachment = Attachment.sample()

        then:
        attachment.id != null
        attachment.fileName != null
        attachment.contentType != null
        attachment.data != null
    }

    def "첨부파일의 데이터 존재 여부를 확인할 수 있다"() {
        given:
        def attachment = Attachment.sample()

        when:
        def hasData = attachment.hasData()

        then:
        hasData instanceof Boolean
    }

    def "첨부파일의 크기를 확인할 수 있다"() {
        given:
        def attachment = Attachment.sample()

        when:
        def size = attachment.getSize()

        then:
        size >= 0
    }
}