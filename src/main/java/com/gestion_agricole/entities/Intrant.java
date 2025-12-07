package com.gestion_agricole.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal; // Import de BigDecimal

 //Représente un intrant agricole
 // tel que défini dans schema.sql.
@Entity
@Table(name = "Intrant") 
public class Intrant {
	private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String unite;
    private BigDecimal quantite; // Stock disponible
    private Integer seuilAlerte; // Niveau de stock minimum

    // Constructeurs
    public Intrant() {
    }

    public Intrant(String nom, String unite, BigDecimal quantite, Integer seuilAlerte) {
        this.nom = nom;
        this.unite = unite;
        this.quantite = quantite;
        this.seuilAlerte = seuilAlerte;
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

    public String getUnite() {
        return unite;
    }

    public void setUnite(String unite) {
        this.unite = unite;
    }

    public BigDecimal getQuantite() { 
        return quantite;
    }

    public void setQuantite(BigDecimal quantite) {
        this.quantite = quantite;
    }

    public Integer getSeuilAlerte() {
        return seuilAlerte;
    }

    public void setSeuilAlerte(Integer seuilAlerte) {
        this.seuilAlerte = seuilAlerte;
    }
}