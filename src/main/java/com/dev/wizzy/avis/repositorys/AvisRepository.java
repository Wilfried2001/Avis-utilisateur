package com.dev.wizzy.avis.repositorys;

import com.dev.wizzy.avis.models.Avis;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AvisRepository extends JpaRepository<Avis, Long> {
}
