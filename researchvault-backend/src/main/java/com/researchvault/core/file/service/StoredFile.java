package com.researchvault.core.file.service;

import com.researchvault.core.paper.domain.model.FileType;

public record StoredFile(String key, FileType fileType) {

}
