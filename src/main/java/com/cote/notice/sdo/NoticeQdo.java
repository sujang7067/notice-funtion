package com.cote.notice.sdo;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class NoticeQdo {
    private String keyword;
    private boolean titleOnly;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private int offset;
    private int limit;
}
