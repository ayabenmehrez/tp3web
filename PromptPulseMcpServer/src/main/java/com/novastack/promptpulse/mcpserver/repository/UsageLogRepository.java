
package com.novastack.promptpulse.mcpserver.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.novastack.promptpulse.mcpserver.model.UsageLog;

public interface UsageLogRepository extends JpaRepository<UsageLog, Long> {

    List<UsageLog> findByEngineerIdAndUsedAtGreaterThanEqual(
            Long engineerId,
            LocalDateTime startDate
    );

}
