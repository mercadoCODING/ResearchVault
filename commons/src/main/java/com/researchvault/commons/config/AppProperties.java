package com.researchvault.commons.config;


import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@ConfigurationProperties(prefix = "researchvault")
@Validated
public record AppProperties(@NotBlank String storageDir, boolean devAutoIndex) {

}


