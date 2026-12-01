package com.researchvault.core.paper.domain.model;

import com.researchvault.commons.entity.AuditableEntity;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "papers")
public class Paper extends AuditableEntity {

    @Column(nullable = false, length = 500)
    private String title;

    @Column(name ="publication_year" , nullable = false)
    private int publicationYear;

    private Integer pages;

    @Column(name = "size_bytes", nullable = false)
    private long sizeBytes;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false , length = 20)
    private PaperStatus paperStatus;

    @Enumerated(EnumType.STRING)
    @Column(name = "file_type", nullable = false, length = 10)
    private FileType fileType;

    @Column(name = "abstract_text")
    private String abstractText;

    @Column(name = "original_filename" , nullable = false)
    private String originalFileName;

    @Column(name = "storage_path", nullable = false , length = 500)
    private String storagePath;

    @ElementCollection
    @CollectionTable(name = "paper_authors", joinColumns = @JoinColumn(name = "paper_id"))
    @Column(name = "name", nullable = false)
    private List<String> authors = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "paper_topics", joinColumns = @JoinColumn(name = "paper_id"))
    @Column(name = "name", nullable = false)
    private Set<String> topics = new LinkedHashSet<>();

    protected Paper() { } //jpa


    public Paper(String title, int publicationYear, long sizeBytes, Integer pages, String originalFileName,
        String storagePath, FileType fileType, PaperStatus status, List<String> authors) {
        this.title = title;
        this.publicationYear = publicationYear;
        this.pages = pages;
        this.sizeBytes = sizeBytes;
        this.originalFileName = originalFileName;
        this.storagePath = storagePath;
        this.fileType = fileType;
        this.paperStatus = status;
        this.authors.addAll(authors);
    }

    public String getTitle() {
        return title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public Integer getPages() {
        return pages;
    }

    public long getSizeBytes() {
        return sizeBytes;
    }

    public PaperStatus getPaperStatus() {
        return paperStatus;
    }

    public String getAbstractText() {
        return abstractText;
    }

    public String getOriginalFileName() {
        return originalFileName;
    }

    public String getStoragePath() {
        return storagePath;
    }

    public FileType getFileType() { return fileType; }

    public List<String> getAuthors() {
        return authors;
    }

    public Set<String> getTopics() {
        return topics;
    }


}


