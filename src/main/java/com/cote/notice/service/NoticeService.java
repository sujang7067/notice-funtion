package com.cote.notice.service;

import com.cote.notice.domain.Attachment;
import com.cote.notice.domain.Notice;
import com.cote.notice.sdo.NoticeCdo;
import com.cote.notice.sdo.NoticeDetailRdo;
import com.cote.notice.sdo.NoticeListRdo;
import com.cote.notice.sdo.NoticeQdo;
import com.cote.notice.sdo.NoticeUdo;
import com.cote.notice.store.jpa.NoticeStore;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NoticeService {
    private final NoticeStore noticeStore;

    @Transactional
    @CacheEvict(value = {"noticeList", "noticeSearch"}, allEntries = true)
    public NoticeDetailRdo registry(NoticeCdo cdo, List<MultipartFile> files) throws IOException {
        List<Attachment> attachments = createAttachments(files);

        return NoticeDetailRdo.from(
            noticeStore.save(
                Notice.builder()
                    .title(cdo.getTitle())
                    .content(cdo.getContent())
                    .startAt(cdo.getStartAt())
                    .endAt(cdo.getEndAt())
                    .author(cdo.getAuthor())
                    .attachments(attachments)
                    .build()
            )
        );
    }

    @Transactional
    @CacheEvict(value = {"noticeList", "noticeSearch"}, allEntries = true)
    @CachePut(value = "noticeDetail", key = "#id")
    public NoticeDetailRdo modify(Long id, NoticeUdo udo, List<MultipartFile> files) throws IOException {
        Notice existingNotice = noticeStore.findById(id);

        List<Attachment> attachments = createAttachments(files);

        return NoticeDetailRdo.from(
            noticeStore.save(
                Notice.builder()
                    .id(existingNotice.getId())
                    .title(udo.getTitle())
                    .content(udo.getContent())
                    .startAt(udo.getStartAt())
                    .endAt(udo.getEndAt())
                    .author(udo.getAuthor())
                    .createdAt(existingNotice.getCreatedAt())
                    .viewCount(existingNotice.getViewCount())
                    .attachments(attachments)
                    .build()
            )
        );
    }

    private List<Attachment> createAttachments(List<MultipartFile> files) throws IOException {
        if (files == null || files.isEmpty()) {
            return new ArrayList<>();
        }

        List<Attachment> attachments = new ArrayList<>();
        for (MultipartFile file : files) {
            Attachment attachment = Attachment.builder()
                .fileName(file.getOriginalFilename())
                .contentType(file.getContentType())
                .data(file.getBytes())
                .build();
            attachments.add(attachment);
        }
        return attachments;
    }

    @Transactional
    @CacheEvict(value = {"noticeDetail", "noticeList", "noticeSearch"}, allEntries = true)
    public void delete(Long id) {
        noticeStore.deleteById(id);
    }

    @Transactional
    @CachePut(value = "noticeDetail", key = "#id")
    public NoticeDetailRdo findById(Long id) {
        return NoticeDetailRdo.from(
            noticeStore.save(
                noticeStore.findById(id)
                    .incrementViewCount() // 방문수
            )
        );
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "noticeSearch", key = "#qdo.keyword + '_' + #qdo.titleOnly + '_' + #qdo.startDate + '_' + #qdo.endDate + '_' + #qdo.offset + '_' + #qdo.limit", condition = "#qdo.keyword != null")
    public NoticeListRdo findAll(NoticeQdo qdo) {
        return noticeStore.findAll(qdo);
    }

    @Transactional(readOnly = true)
    @Cacheable(value = "noticeList", key = "'list_' + #qdo.offset + '_' + #qdo.limit", condition = "#qdo.keyword == null")
    public NoticeListRdo findAllWithoutSearch(NoticeQdo qdo) {
        return noticeStore.findAll(qdo);
    }
}