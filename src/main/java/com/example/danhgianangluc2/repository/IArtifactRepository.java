package com.example.danhgianangluc2.repository;

import com.example.danhgianangluc2.model.Artifact;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IArtifactRepository extends JpaRepository<Artifact, Long> {

    Page<Artifact> findByNameContainingIgnoreCaseOrOriginContainingIgnoreCase(
            String name,
            String origin,
            Pageable pageable
    );
}