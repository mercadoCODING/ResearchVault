package com.researchvault.core.paper.domain.repository;

import com.researchvault.core.paper.domain.model.Paper;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaperRepository extends JpaRepository< Paper, String> {

}
