package com.researchvault.core.file.service;

import java.nio.file.Path;
import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {

    StoredFile storeFile(MultipartFile file);

    void deleteStoredFile(String key);

    Path pathOf(String key);
}
