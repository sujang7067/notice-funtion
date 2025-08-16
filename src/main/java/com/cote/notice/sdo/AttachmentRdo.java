package com.cote.notice.sdo;

import com.cote.notice.domain.Attachment;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class AttachmentRdo {
    private Long id;
    private String fileName;

    public static AttachmentRdo from(Attachment attachment) {
        return new AttachmentRdo(
            attachment.getId(),
            attachment.getFileName()
        );
    }
}