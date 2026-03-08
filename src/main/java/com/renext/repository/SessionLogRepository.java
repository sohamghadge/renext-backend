package com.renext.repository;

import com.renext.model.SessionLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface SessionLogRepository extends JpaRepository<SessionLog, UUID> {

    Page<SessionLog> findByUserIdOrderByTimestampDesc(UUID userId, Pageable pageable);

    List<SessionLog> findByUserIdAndTimestampBetweenOrderByTimestampDesc(
            UUID userId,
            LocalDateTime from,
            LocalDateTime to
    );

    List<SessionLog> findByActionOrderByTimestampDesc(String action, Pageable pageable);
}
