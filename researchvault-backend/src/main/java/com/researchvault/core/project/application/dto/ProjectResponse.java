package com.researchvault.core.project.application.dto;

import java.time.Instant;
import java.util.List;

public record ProjectResponse(String id, String name, String description, List<String> paperIds, int paperCount,
                              int conversationCount, Instant createdAt, Instant updatedAt) {



}
