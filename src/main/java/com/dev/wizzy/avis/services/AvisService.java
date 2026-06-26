package com.dev.wizzy.avis.services;

import com.dev.wizzy.avis.models.Avis;
import com.dev.wizzy.avis.repositorys.AvisRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class AvisService {
    private final AvisRepository avisRepository;

    public AvisService(AvisRepository avisRepository) {
        this.avisRepository = avisRepository;
    }

    public void creerAvis(Avis avis) {
        this.avisRepository.save(avis);
    }
}
