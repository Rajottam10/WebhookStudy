package com.learning.ai.webhooklearning.utils;

import com.learning.ai.webhooklearning.services.CommitRecordService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;

@Slf4j
@Component
@RequiredArgsConstructor
public class CommitPoller {

    private final GithubClient githubClient;
    private final CommitRecordService commitRecordService;

    @Scheduled(fixedDelayString = "${github.poll.interval-ms}")
    public void poll() {
        try {
            JsonNode commits = githubClient.fetchRecentCommits();
            commitRecordService.saveNewCommits(commits);
        } catch (Exception e) {
            log.error("Polling failed, will retry on next run", e);
        }
    }
}
