package com.learning.ai.webhooklearning.services;

import tools.jackson.databind.JsonNode;

public interface CommitRecordService {
    void saveCommits(String payload);
    void saveNewCommits(JsonNode commits);
}
