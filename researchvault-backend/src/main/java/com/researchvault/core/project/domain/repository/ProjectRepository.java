package com.researchvault.core.project.domain.repository;

import com.researchvault.core.project.domain.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProjectRepository extends JpaRepository<Project, String> {

}
