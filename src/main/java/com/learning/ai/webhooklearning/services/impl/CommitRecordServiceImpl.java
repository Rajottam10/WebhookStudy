package com.learning.ai.webhooklearning.services.impl;

import com.learning.ai.webhooklearning.entities.CommitRecord;
import com.learning.ai.webhooklearning.repositories.CommitRecordRepository;
import com.learning.ai.webhooklearning.services.CommitRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

@Slf4j
@Service
public class CommitRecordServiceImpl implements CommitRecordService {
    private final CommitRecordRepository commitRecordRepository;
    private final ObjectMapper objectMapper;

    public CommitRecordServiceImpl(CommitRecordRepository commitRecordRepository, ObjectMapper objectMapper){
        this.commitRecordRepository = commitRecordRepository;
        this.objectMapper = objectMapper;
    }

    @Transactional
    public void saveCommits(String payload) {
        try {
            JsonNode commits = objectMapper.readTree(payload).path("commits");

            for (JsonNode commit : commits) {
                String sha = commit.path("id").asText();

                if (sha.isBlank() || commitRecordRepository.existsBySha(sha)) {
                    log.info("Skipping commit: {}", sha);
                    continue;
                }

                CommitRecord record = new CommitRecord();
                record.setSha(sha);
                commitRecordRepository.save(record);
                log.info("Saved commit: {}", sha);
            }
        } catch (RuntimeException e) {
            throw new IllegalArgumentException("Invalid webhook payload", e);
        }
    }

    @Transactional
    public void saveNewCommits(JsonNode commits) {
        for (JsonNode commit : commits) {
            String sha = commit.path("sha").asText();

            if (sha.isBlank() || commitRecordRepository.existsBySha(sha)) {
                continue;
            }
            CommitRecord record = new CommitRecord();
            record.setSha(sha);
            commitRecordRepository.save(record);
            log.info("Saved commit: {}", sha);
        }
    }
}
