package com.cote.notice.store.jpa.repository;

import com.cote.notice.store.jpa.jpo.AttachmentJpo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AttachmentRepository extends JpaRepository<AttachmentJpo, Long> {
}