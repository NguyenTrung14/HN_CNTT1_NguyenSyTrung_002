package com.example.danhgianangluc2.service;

import com.example.danhgianangluc2.model.Artifact;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IArtifactService {

    Page<Artifact> findAll(String keyword, Pageable pageable);

    Artifact findById(Long id);

    void save(Artifact artifact);

    void delete(Long id);
}