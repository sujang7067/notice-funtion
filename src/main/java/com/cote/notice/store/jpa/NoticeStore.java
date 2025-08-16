package com.cote.notice.store.jpa;

import com.cote.notice.domain.Notice;
import com.cote.notice.exception.NoticeNotFoundException;
import com.cote.notice.sdo.NoticeListRdo;
import com.cote.notice.sdo.NoticeQdo;
import com.cote.notice.sdo.NoticeRdo;
import com.cote.notice.store.jpa.jpo.NoticeJpo;
import com.cote.notice.store.jpa.jpo.NoticeJpo_;
import com.cote.notice.store.jpa.repository.NoticeRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class NoticeStore {
    private final NoticeRepository noticeRepository;
    private final EntityManager entityManager;

    public Notice save(Notice notice) {
        return noticeRepository.save(new NoticeJpo(notice)).toDomain();
    }

    public Notice findById(Long id) {
        return noticeRepository.findByIdWithAttachments(id)
            .map(NoticeJpo::toDomain)
            .orElseThrow(() -> new NoticeNotFoundException(id));
    }

    public void deleteById(Long id) {
        if (!noticeRepository.existsById(id)) {
            throw new NoticeNotFoundException(id);
        }
        noticeRepository.deleteById(id);
    }

    public NoticeListRdo findAll(NoticeQdo qdo) {
        return new NoticeListRdo(
            findAllList(qdo).stream()
                .map(NoticeRdo::from)
                .toList(),
            findAllCount(qdo)
        );
    }

    private List<Notice> findAllList(NoticeQdo qdo) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<NoticeJpo> criteriaQuery = criteriaBuilder.createQuery(NoticeJpo.class);
        Root<NoticeJpo> root = criteriaQuery.from(NoticeJpo.class);

        // N+1 문제 해결을 위한 Fetch Join
        root.fetch("attachments", jakarta.persistence.criteria.JoinType.LEFT);

        criteriaQuery.where(buildPredicate(criteriaBuilder, root, qdo));
        criteriaQuery.orderBy(criteriaBuilder.desc(root.get(NoticeJpo_.createdAt)));
        criteriaQuery.distinct(true); // Fetch join으로 인한 중복 제거

        return entityManager.createQuery(criteriaQuery)
            .setFirstResult(qdo.getOffset())
            .setMaxResults(qdo.getLimit())
            .setHint("org.hibernate.cacheable", true)
            .setHint("org.hibernate.readOnly", true)
            .getResultList()
            .stream()
            .map(NoticeJpo::toDomain)
            .toList();
    }

    private long findAllCount(NoticeQdo qdo) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Long> criteriaQuery = criteriaBuilder.createQuery(Long.class);
        Root<NoticeJpo> root = criteriaQuery.from(NoticeJpo.class);

        criteriaQuery.select(criteriaBuilder.count(root));
        criteriaQuery.where(buildPredicate(criteriaBuilder, root, qdo));

        return entityManager.createQuery(criteriaQuery).getSingleResult();
    }

    private Predicate buildPredicate(CriteriaBuilder criteriaBuilder, Root<NoticeJpo> root, NoticeQdo qdo) {
        Predicate predicate = criteriaBuilder.conjunction();

        if (qdo.getKeyword() != null && !qdo.getKeyword().trim().isEmpty()) {
            String likePattern = "%" + qdo.getKeyword().toLowerCase() + "%";

            if (qdo.isTitleOnly()) {
                predicate = criteriaBuilder.and(
                    predicate,
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get(NoticeJpo_.title)),
                        likePattern
                    )
                );
            } else {
                predicate = criteriaBuilder.and(
                    predicate,
                    criteriaBuilder.or(
                        criteriaBuilder.like(
                            criteriaBuilder.lower(root.get(NoticeJpo_.title)),
                            likePattern
                        ),
                        criteriaBuilder.like(
                            criteriaBuilder.lower(root.get(NoticeJpo_.content)),
                            likePattern
                        )
                    )
                );
            }
        }

        if (qdo.getStartDate() != null) {
            predicate = criteriaBuilder.and(
                predicate,
                criteriaBuilder.greaterThanOrEqualTo(root.get(NoticeJpo_.createdAt), qdo.getStartDate())
            );
        }

        if (qdo.getEndDate() != null) {
            predicate = criteriaBuilder.and(
                predicate,
                criteriaBuilder.lessThanOrEqualTo(root.get(NoticeJpo_.createdAt), qdo.getEndDate())
            );
        }

        return predicate;
    }
}