package com.researchvault.core.project.application.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UpdateProjectRequest(@NotBlank @Size(max = 80) String name,
                                   @Size(max = 300) String description) {

}
