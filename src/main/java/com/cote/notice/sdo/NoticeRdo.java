package com.cote.notice.sdo;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.cote.notice.domain.Notice;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class NoticeRdo {
    private Long id;

    private String title;

    private LocalDate startAt;

    private LocalDate endAt;

    private boolean hasAttachment;

    private LocalDateTime createdAt;

    private Long viewCount;

    private String author;

    public static NoticeRdo from(Notice notice) {
        return new NoticeRdo(
            notice.getId(),
            notice.getTitle(),
            notice.getStartAt() != null ? notice.getStartAt().toLocalDate() : null,
            notice.getEndAt() != null ? notice.getEndAt().toLocalDate() : null,
            notice.hasAttachments(),
            notice.getCreatedAt(),
            notice.getViewCount(),
            notice.getAuthor()
        );
    }
}