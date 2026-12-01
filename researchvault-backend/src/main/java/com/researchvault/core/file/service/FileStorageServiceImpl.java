package com.researchvault.core.file.service;

import com.researchvault.commons.config.AppProperties;
import com.researchvault.commons.exception.BadRequestException;
import com.researchvault.core.paper.domain.model.FileType;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.UUID;
import org.apache.tika.Tika;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class FileStorageServiceImpl implements FileStorageService {

    private static final Logger log = LoggerFactory.getLogger(FileStorageServiceImpl.class);
    private static final String UNSUPPORTED = "Only PDF and Word (.docx) files are supported.";
    private static final int SNIFF_BYTES = 8192;
    private static final Tika TIKA = new Tika();
    private static final Set<String> ZIP_FAMILY = Set.of(
        "application/zip",
        "application/x-tika-ooxml",
        FileType.DOCX.mediaType());
    private final Path root;



    public FileStorageServiceImpl(AppProperties props) {
        this.root = Path.of(props.storageDir()).toAbsolutePath().normalize();
        try {
            Files.createDirectories(root);
        } catch(IOException e) {
            throw new UncheckedIOException("Cannot create storage directory " + root, e);
        }
    }

    @Override
    public StoredFile storeFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("A file is required.");
        }
        try (InputStream in = new BufferedInputStream(file.getInputStream(), SNIFF_BYTES * 2)) {
            in.mark(SNIFF_BYTES);
            byte[] header = in.readNBytes(SNIFF_BYTES);
            in.reset();

            FileType type = detect(header);
            String key = UUID.randomUUID() + "." + type.extension();
            Files.copy(in, pathOf(key));
            return new StoredFile(key, type);
        } catch (IOException e) {
            throw new UncheckedIOException("Failed to store file", e);
        }
    }

    @Override
    public void deleteStoredFile(String key) {
        try {
            Files.deleteIfExists(pathOf(key));
        } catch (IOException e) {
            log.warn("Could not delete stored file {}", key, e);
        }
    }

    @Override
    public Path pathOf(String key) {
        Path path = root.resolve(key).normalize();
        if (!path.startsWith(root)) {
            throw new IllegalArgumentException("Invalid storage key");
        }
        return path;
    }

    private FileType detect(byte[] header) {
        String mime = TIKA.detect(header);
        if (FileType.PDF.mediaType().equals(mime)) {
            return FileType.PDF;
        }
        if (ZIP_FAMILY.contains(mime)) {
            return FileType.DOCX;
        }
        throw new BadRequestException(UNSUPPORTED);
    }

}
