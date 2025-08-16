package com.cote.notice.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Attachment {
    private Long id;
    private String fileName;
    private String contentType;
    private byte[] data;
    private Long noticeId;

    public boolean hasData() {
        return data != null && data.length > 0;
    }

    public long getSize() {
        return data != null ? data.length : 0;
    }

    public static Attachment sample() {
        return new Attachment(
            1L,
            "공지 로고",
            "image/png",
            "로고 데이터".getBytes(),
            1L
        );
    }
}