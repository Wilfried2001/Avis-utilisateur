package com.dev.wizzy.avis.models;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "validation")
public class Validation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Instant creation;
    private Instant activation;
    private Instant expiration;
    private String code;

    @OneToOne(cascade = CascadeType.ALL)
    private Utilisateur utilisateur;

    public Validation() {
    }

    public Validation(Instant creation, Instant activation, Instant expiration, String code, Utilisateur utilisateur) {
        this.creation = creation;
        this.activation = activation;
        this.expiration = expiration;
        this.code = code;
        this.utilisateur = utilisateur;
    }

    public Long getId() {
        return id;
    }

    public Instant getCreation() {
        return creation;
    }

    public Instant getActivation() {
        return activation;
    }

    public Instant getExpiration() {
        return expiration;
    }

    public String getCode() {
        return code;
    }

    public Utilisateur getUtilisateur() {
        return utilisateur;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCreation(Instant creation) {
        this.creation = creation;
    }

    public void setActivation(Instant activation) {
        this.activation = activation;
    }

    public void setExpiration(Instant expiration) {
        this.expiration = expiration;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }
}
