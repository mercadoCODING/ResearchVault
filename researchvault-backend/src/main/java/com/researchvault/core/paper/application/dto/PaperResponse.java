package com.researchvault.core.paper.application.dto;

import com.researchvault.core.paper.domain.model.Paper;
import java.time.Instant;
import java.util.List;

public record PaperResponse(String id, String title, List<String> authors, int year, Integer pages,
                            long sizeBytes, String fileType, String status, String abstractText,
                            List<String> topics, Instant uploadedAt) {


    public static PaperResponse from(Paper p) {
        return new PaperResponse(
            p.getId(), p.getTitle(), List.copyOf(p.getAuthors()), p.getPublicationYear(),
            p.getPages(), p.getSizeBytes(),  p.getFileType().value(), p.getPaperStatus().name(), p.getAbstractText(),
            p.getTopics().stream().sorted().toList(), p.getCreatedAt());
    }

}
