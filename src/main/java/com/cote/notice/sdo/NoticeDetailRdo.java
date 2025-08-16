package com.cote.notice.sdo;

import java.time.LocalDateTime;
import java.util.List;

import com.cote.notice.domain.Notice;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class NoticeDetailRdo {
    private Long id;

    private String title;

    private String content;

    private LocalDateTime startAt;

    private LocalDateTime endAt;

    private LocalDateTime createdAt;

    private Long viewCount;

    private String author;

    private List<AttachmentRdo> attachments;

    public static NoticeDetailRdo from(Notice notice) {
        return NoticeDetailRdo.builder()
            .id(notice.getId())
            .title(notice.getTitle())
            .content(notice.getContent())
            .startAt(notice.getStartAt())
            .endAt(notice.getEndAt())
            .createdAt(notice.getCreatedAt())
            .viewCount(notice.getViewCount())
            .author(notice.getAuthor())
            .attachments(notice.getAttachments().stream()
                             .map(AttachmentRdo::from)
                             .toList())
            .build();
    }

    public static NoticeDetailRdo sample() {
        return NoticeDetailRdo.builder()
            .id(1L)
            .title("공지사항")
            .content("공지사항 테스트")
            .startAt(LocalDateTime.now())
            .endAt(LocalDateTime.now())
            .createdAt(LocalDateTime.now())
            .viewCount(3L)
            .author("시스템 관리자")
            .build();
    }
}