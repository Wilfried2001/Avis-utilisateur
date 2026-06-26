package com.dev.wizzy.avis.models;

import com.dev.wizzy.avis.TypeRole;
import jakarta.persistence.*;

@Entity
@Table(name = "role")
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Enumerated(EnumType.STRING)
    private TypeRole libelle;

    public Role() {
    }

    public Role(TypeRole libelle) {
        this.libelle = libelle;
    }

    public Long getId() {
        return id;
    }

    public TypeRole getLibelle() {
        return libelle;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setLibelle(TypeRole libelle) {
        this.libelle = libelle;
    }
}
