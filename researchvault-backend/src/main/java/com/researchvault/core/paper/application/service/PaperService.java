package com.researchvault.core.paper.application.service;

import com.researchvault.core.paper.application.dto.PaperResponse;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

public interface PaperService {

    List<PaperResponse> fetchByList();

    PaperResponse create(MultipartFile file, String title, List<String> authors, int year);

    void delete(String id);

}
