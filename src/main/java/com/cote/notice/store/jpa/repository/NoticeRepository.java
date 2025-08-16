package com.cote.notice.store.jpa.repository;

import com.cote.notice.store.jpa.jpo.NoticeJpo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NoticeRepository extends JpaRepository<NoticeJpo, Long> {
    
    @Query("SELECT n FROM NoticeJpo n LEFT JOIN FETCH n.attachments WHERE n.id = :id")
    Optional<NoticeJpo> findByIdWithAttachments(@Param("id") Long id);
}