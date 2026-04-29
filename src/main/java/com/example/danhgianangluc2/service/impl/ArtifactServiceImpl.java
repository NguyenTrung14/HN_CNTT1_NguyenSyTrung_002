package com.example.danhgianangluc2.service.impl;

import com.example.danhgianangluc2.model.Artifact;
import com.example.danhgianangluc2.repository.IArtifactRepository;
import com.example.danhgianangluc2.service.IArtifactService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ArtifactServiceImpl implements IArtifactService {

    private final IArtifactRepository artifactRepository;

    @Override
    public Page<Artifact> findAll(String keyword, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return artifactRepository.findAll(pageable);
        }

        return artifactRepository.findByNameContainingIgnoreCaseOrOriginContainingIgnoreCase(
                keyword,
                keyword,
                pageable
        );
    }

    @Override
    public Artifact findById(Long id) {
        return artifactRepository.findById(id).orElseThrow();
    }

    @Override
    public void save(Artifact artifact) {
        artifactRepository.save(artifact);
    }

    @Override
    public void delete(Long id) {
        artifactRepository.deleteById(id);
    }
}