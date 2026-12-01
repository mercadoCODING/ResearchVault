package com.researchvault.core.paper.application.service;

import com.researchvault.commons.config.AppProperties;
import com.researchvault.commons.exception.BadRequestException;
import com.researchvault.commons.exception.NotFoundException;
import com.researchvault.core.file.service.DocumentInfo;
import com.researchvault.core.file.service.DocumentInspector;
import com.researchvault.core.file.service.FileStorageService;
import com.researchvault.core.file.service.StoredFile;
import com.researchvault.core.paper.application.dto.PaperResponse;
import com.researchvault.core.paper.domain.model.Paper;
import com.researchvault.core.paper.domain.model.PaperStatus;
import com.researchvault.core.paper.domain.repository.PaperRepository;
import java.time.Year;
import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PaperServiceImpl implements PaperService {

    private final PaperRepository paperRepository;
    private final FileStorageService fileStorageService;
    private final AppProperties appProperties;
    private final DocumentInspector documentInspector;

    public PaperServiceImpl(PaperRepository paperRepository, FileStorageService fileStorageService,
        AppProperties appProperties, DocumentInspector documentInspector) {
        this.paperRepository = paperRepository;
        this.fileStorageService = fileStorageService;
        this.appProperties = appProperties;
        this.documentInspector = documentInspector;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PaperResponse> fetchByList() {
        return paperRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt"))
            .stream()
            .map(PaperResponse::from)
            .toList();
    }


    @Override
    public PaperResponse create(MultipartFile file, String title, List<String> authors, int year) {
        if(!StringUtils.hasText(title)) {
            throw new BadRequestException("Title is Required");
        }

        int maxYear = Year.now().getValue() + 1;

        if(year < 1900 || year > maxYear) {
            throw new BadRequestException("Year must be between 1900 and " + maxYear + ".");
        }

        StoredFile stored = fileStorageService.storeFile(file);

        try {
            DocumentInfo info = documentInspector.inspect(fileStorageService.pathOf(stored.key()), stored.fileType());

            Paper paper = new Paper(
                title.trim(), year, file.getSize(), info.pages(), originalName(file),
                stored.key(), stored.fileType(),
                appProperties.devAutoIndex() ? PaperStatus.INDEXED : PaperStatus.PROCESSING,
                clean(authors));

            return PaperResponse.from(paperRepository.saveAndFlush(paper));
        } catch (RuntimeException e) {
            fileStorageService.deleteStoredFile(stored.key());
            throw e;
        }
    }

    @Override
    public void delete(String id) {
        Paper paper = find(id);
        paperRepository.delete(paper);
        paperRepository.flush();
        fileStorageService.deleteStoredFile(paper.getStoragePath());
    }

    private Paper find(String id) {
        return paperRepository.findById(id)
            .orElseThrow(() -> new NotFoundException("Paper not found: " + id));
    }

    private List<String> clean(List<String> values) {
        if(values == null) return List.of();
        return values.stream().filter(StringUtils::hasText).map(String::trim).distinct().toList();
    }

    private String originalName(MultipartFile file) {
        String name = file.getOriginalFilename();
        if (!StringUtils.hasText(name)) return "document";
        name = name.substring(Math.max(name.lastIndexOf('/'), name.lastIndexOf('\\')) + 1);
        return name.length() > 255 ? name.substring(name.length() - 255) : name;
    }
}
