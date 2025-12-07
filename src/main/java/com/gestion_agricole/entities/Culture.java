package com.gestion_agricole.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table; 
import java.time.LocalDate;

// Représente une culture agricole (parcelle/récolte) dans la base de données
@Table(name = "Culture") 
public class Culture {
	private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String variete;
    private LocalDate dateSemis;
    private Double superficie;
    private String statut;
    
    private LocalDate dateRecoltePrevue; 

    // Constructeurs
    public Culture() {
    }

    public Culture(String nom, String variete, LocalDate dateSemis, Double superficie, String statut, LocalDate dateRecoltePrevue) {
        this.nom = nom;
        this.variete = variete;
        this.dateSemis = dateSemis;
        this.superficie = superficie;
        this.statut = statut;
        this.dateRecoltePrevue = dateRecoltePrevue;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getVariete() {
        return variete;
    }

    public void setVariete(String variete) {
        this.variete = variete;
    }

    public LocalDate getDateSemis() {
        return dateSemis;
    }

    public void setDateSemis(LocalDate dateSemis) {
        this.dateSemis = dateSemis;
    }

    public Double getSuperficie() {
        return superficie;
    }

    public void setSuperficie(Double superficie) {
        this.superficie = superficie;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
    
    // NOUVEAUX GETTER ET SETTER
    public LocalDate getDateRecoltePrevue() {
        return dateRecoltePrevue;
    }

    public void setDateRecoltePrevue(LocalDate dateRecoltePrevue) {
        this.dateRecoltePrevue = dateRecoltePrevue;
    }
}