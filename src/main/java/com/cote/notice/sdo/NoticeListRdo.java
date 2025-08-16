package com.cote.notice.sdo;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;

@Data
@Getter
@AllArgsConstructor
public class NoticeListRdo {
    private List<NoticeRdo> list;
    private long total;
}
