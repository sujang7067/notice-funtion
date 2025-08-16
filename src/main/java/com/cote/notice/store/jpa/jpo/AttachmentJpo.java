package com.cote.notice.store.jpa.jpo;

import com.cote.notice.domain.Attachment;
import jakarta.persistence.Basic;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "attachment")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttachmentJpo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    private String contentType;

    @Lob
    @Basic(fetch = FetchType.LAZY)
    private byte[] data;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "notice_id")
    private NoticeJpo notice;

    public AttachmentJpo(Attachment attachment) {
        this.id = attachment.getId();
        this.fileName = attachment.getFileName();
        this.contentType = attachment.getContentType();
        this.data = attachment.getData();
    }

    public Attachment toDomain() {
        return new Attachment(
            this.id,
            this.fileName,
            this.contentType,
            this.data,
            this.notice.getId()
        );
    }
}