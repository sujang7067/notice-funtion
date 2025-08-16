package com.cote.notice.store.jpa.jpo;

import com.cote.notice.domain.Attachment;
import com.cote.notice.domain.Notice;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "notice", indexes = {
    @Index(name = "idx_notice_created_at", columnList = "createdAt"),
    @Index(name = "idx_notice_title", columnList = "title"),
    @Index(name = "idx_notice_author", columnList = "author"),
    @Index(name = "idx_notice_start_end_at", columnList = "startAt, endAt")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NoticeJpo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Lob
    private String content;

    private LocalDateTime startAt;

    private LocalDateTime endAt;

    private LocalDateTime createdAt;

    private Long viewCount;

    private String author;

    @OneToMany(mappedBy = "notice", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<AttachmentJpo> attachments = new ArrayList<>();

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        if (this.viewCount == null) {
            this.viewCount = 0L;
        }
    }

    public NoticeJpo(Notice notice) {
        this.id = notice.getId();
        this.title = notice.getTitle();
        this.content = notice.getContent();
        this.startAt = notice.getStartAt();
        this.endAt = notice.getEndAt();
        this.createdAt = notice.getCreatedAt();
        this.viewCount = notice.getViewCount();
        this.author = notice.getAuthor();
        
        if (notice.getAttachments() != null) {
            this.attachments = notice.getAttachments().stream()
                .map(AttachmentJpo::new)
                .collect(Collectors.toList());
            
            this.attachments.forEach(attachment -> attachment.setNotice(this));
        }
    }

    public Notice toDomain() {
        List<Attachment> domainAttachments = this.attachments != null ? 
            this.attachments.stream()
                .map(AttachmentJpo::toDomain)
                .collect(Collectors.toList()) : 
            new ArrayList<>();
            
        return new Notice(
            this.id,
            this.title,
            this.content,
            this.startAt,
            this.endAt,
            this.createdAt,
            this.viewCount,
            this.author,
            domainAttachments
        );
    }
}