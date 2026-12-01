package com.researchvault.core.paper.application.dto;

import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public record PaperIdsRequest(@NotEmpty List<String> paperIds) {}
