package com.researchvault.core.paper.domain.model;

import java.util.Locale;

public enum FileType {


    PDF("pdf", "application/pdf"),
    DOCX("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document");

    private final String extension;
    private final String mediaType;

    FileType(String extension, String mediaType) {
        this.extension = extension;
        this.mediaType = mediaType;
    }

    public String extension() { return extension; }
    public String mediaType() { return mediaType; }


    public String value() { return name().toLowerCase(Locale.ROOT); }
}
