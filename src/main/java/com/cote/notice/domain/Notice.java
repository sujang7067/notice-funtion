package com.cote.notice.domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.cote.notice.sdo.NoticeCdo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notice {
    private Long id;

    private String title;

    private String content;

    private LocalDateTime startAt;

    private LocalDateTime endAt;

    private LocalDateTime createdAt;

    private Long viewCount;

    private String author;

    private List<Attachment> attachments = new ArrayList<>();

    public Notice incrementViewCount() {
        return new Notice(
            this.id,
            this.title,
            this.content,
            this.startAt,
            this.endAt,
            this.createdAt,
            this.viewCount + 1,
            this.author,
            this.attachments
        );
    }

    public Notice withAttachments(List<Attachment> attachments) {
        return new Notice(
            this.id,
            this.title,
            this.content,
            this.startAt,
            this.endAt,
            this.createdAt,
            this.viewCount,
            this.author,
            attachments
        );
    }

    public boolean hasAttachments() {
        return attachments != null && !attachments.isEmpty();
    }

    public static Notice sample() {
        return new Notice(
            1L,
            "공지사항",
            "공지사항 테스트",
            LocalDateTime.now(),
            LocalDateTime.now(),
            LocalDateTime.now(),
            3L,
            "시스템 관리자",
            List.of(Attachment.sample())
        );
    }
}