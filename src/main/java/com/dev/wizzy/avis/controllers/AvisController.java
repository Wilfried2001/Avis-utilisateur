package com.dev.wizzy.avis.controllers;

import com.dev.wizzy.avis.models.Avis;
import com.dev.wizzy.avis.services.AvisService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/avis")
@RestController
public class AvisController {
    private final AvisService avisService;

    public AvisController(AvisService avisService) {
        this.avisService = avisService;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public String creerAvis(@RequestBody Avis avis) {
        this.avisService.creerAvis(avis);
        return "Votre avis a été créé avec succès.";
    }
}
