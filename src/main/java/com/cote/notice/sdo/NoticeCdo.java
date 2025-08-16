package com.cote.notice.sdo;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NoticeCdo {
    private String title;

    private String content;

    private LocalDateTime startAt;

    private LocalDateTime endAt;

    private String author;

    public static NoticeCdo sample() {
        return new NoticeCdo(
            "공지사항",
            "공지사항 테스트",
            LocalDateTime.now(),
            LocalDateTime.now(),
            "시스템 관리자"
        );
    }

}