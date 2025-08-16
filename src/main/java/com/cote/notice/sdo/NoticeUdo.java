package com.cote.notice.sdo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NoticeUdo {
    private String title;
    private String content;
    private LocalDateTime startAt;
    private LocalDateTime endAt;
    private String author;

    public static NoticeUdo sample() {
        return new NoticeUdo(
            "수정된 공지사항",
            "수정된 공지사항 테스트",
            LocalDateTime.now(),
            LocalDateTime.now(),
            "시스템 관리자"
        );
    }
}