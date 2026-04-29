package com.example.danhgianangluc2.controller;

import com.example.danhgianangluc2.model.Artifact;
import com.example.danhgianangluc2.service.IArtifactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/artifacts")
public class ArtifactController {

    private final IArtifactService artifactService;

    @GetMapping
    public String list(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            Model model
    ) {
        Page<Artifact> artifactPage = artifactService.findAll(keyword, PageRequest.of(page, 5));

        model.addAttribute("artifactPage", artifactPage);
        model.addAttribute("keyword", keyword);

        return "artifacts/list";
    }

    @GetMapping("/create")
    public String create(Model model) {
        model.addAttribute("artifact", new Artifact());
        return "artifacts/form";
    }

    @PostMapping("/save")
    public String save(
            @Valid @ModelAttribute("artifact") Artifact artifact,
            BindingResult result
    ) {
        if (result.hasErrors()) {
            return "artifacts/form";
        }

        artifactService.save(artifact);
        return "redirect:/artifacts";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("artifact", artifactService.findById(id));
        return "artifacts/form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        artifactService.delete(id);
        return "redirect:/artifacts";
    }
}