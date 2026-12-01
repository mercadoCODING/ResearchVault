package com.researchvault.core.project.domain.model;

import com.researchvault.commons.entity.AuditableEntity;
import com.researchvault.core.paper.domain.model.Paper;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "projects")
public class Project extends AuditableEntity {

    @Column(nullable = false, length = 80)
    private String name;

    @Column(nullable = false)
    private String description;

    @ManyToMany
    @JoinTable(
        name = "project_papers",
        joinColumns = @JoinColumn(name = "project_id"),
        inverseJoinColumns = @JoinColumn(name = "paper_id"))
    private final Set<Paper> papers = new LinkedHashSet<>();

    protected Project() {
        //jpa
    }

    public Project(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() { return name; }

    public String getDescription() { return description; }

    public Set<Paper> getPapers() { return papers; }


}
