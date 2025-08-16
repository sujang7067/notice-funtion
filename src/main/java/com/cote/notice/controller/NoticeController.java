package com.cote.notice.controller;

import com.cote.notice.sdo.NoticeCdo;
import com.cote.notice.sdo.NoticeDetailRdo;
import com.cote.notice.sdo.NoticeListRdo;
import com.cote.notice.sdo.NoticeQdo;
import com.cote.notice.sdo.NoticeUdo;
import com.cote.notice.service.NoticeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/notices")
@Tag(name = "Notice", description = "공지사항 관리 API")
@RequiredArgsConstructor
public class NoticeController {
    private final NoticeService noticeService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "공지사항 생성", description = "새로운 공지사항을 생성합니다.")
    public NoticeDetailRdo create(
            @Parameter(description = "공지사항 제목", required = true, example = "긴급 서버 점검 안내")
            @RequestParam String title,
            @Parameter(description = "공지사항 내용", required = true, example = "안녕하세요. 安定적인 서비스를 위해 긴급 서버 점검을 진행합니다.")
            @RequestParam String content,
            @Parameter(description = "공지 시작일", example = "2025-08-17T00:00:00")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startAt,
            @Parameter(description = "공지 종료일", example = "2025-08-31T23:59:59")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endAt,
            @Parameter(description = "작성자", required = true, example = "시스템 관리자")
            @RequestParam String author,
            @Parameter(description = "첨부파일") @RequestPart(value = "files", required = false) List<MultipartFile> files
    ) throws IOException {
        return noticeService.registry(new NoticeCdo(title, content, startAt, endAt, author), files);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "공지사항 수정", description = "기존 공지사항을 수정합니다.")
    public NoticeDetailRdo modify(
            @Parameter(description = "공지사항 ID", required = true, example = "1") @PathVariable Long id,
            @Parameter(description = "공지사항 제목", required = true, example = "서버 점검 시간 변경 안내")
            @RequestParam String title,
            @Parameter(description = "공지사항 내용", required = true, example = "서버 점검 시간이 변경되었습니다. 확인 부탁드립니다.")
            @RequestParam String content,
            @Parameter(description = "공지 시작일", example = "2025-08-18T00:00:00")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startAt,
            @Parameter(description = "공지 종료일", example = "2025-08-30T23:59:59")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endAt,
            @Parameter(description = "작성자", required = true, example = "시스템 관리자")
            @RequestParam String author,
            @Parameter(description = "첨부파일") @RequestPart(value = "files", required = false) List<MultipartFile> files
    ) throws IOException {
        return noticeService.modify(id, new NoticeUdo(title, content, startAt, endAt, author), files);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "공지사항 삭제", description = "공지사항을 삭제합니다.")
    public void delete(
            @Parameter(description = "삭제할 공지사항 ID", required = true, example = "1") @PathVariable Long id) {
        noticeService.delete(id);
    }

    @GetMapping("/{id}")
    @Operation(summary = "공지사항 상세 조회", description = "ID로 공지사항 상세 정보를 조회합니다.")
    public NoticeDetailRdo findById(
            @Parameter(description = "조회할 공지사항 ID", required = true, example = "1") @PathVariable Long id) {
        return noticeService.findById(id);
    }

    @GetMapping
    @Operation(summary = "공지사항 목록 조회", description = "검색 조건에 따라 공지사항 목록을 조회합니다.")
    public NoticeListRdo findAll(
            @Parameter(description = "검색 키워드", example = "점검")
            @RequestParam(required = false) String keyword,
            @Parameter(description = "제목만 검색 여부", example = "true")
            @RequestParam(defaultValue = "false") boolean titleOnly,
            @Parameter(description = "검색 시작일", example = "2025-08-01T00:00:00")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @Parameter(description = "검색 종료일", example = "2025-08-31T23:59:59")
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate,
            @Parameter(description = "페이지 오프셋", example = "0")
            @RequestParam(required = false, defaultValue = "0") int offset,
            @Parameter(description = "페이지당 항목 수", example = "10")
            @RequestParam(required = false, defaultValue = "20") int limit
    ) {
        return noticeService.findAll(new NoticeQdo(keyword, titleOnly, startDate, endDate, offset, limit));
    }
}