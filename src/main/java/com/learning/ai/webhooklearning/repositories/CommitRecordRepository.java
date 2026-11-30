package com.learning.ai.webhooklearning.repositories;

import com.learning.ai.webhooklearning.entities.CommitRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommitRecordRepository extends JpaRepository<CommitRecord, Long> {
    Boolean existsBySha(String sha);
}
