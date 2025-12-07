package com.gestion_agricole.entities;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "Finances")
public class Finances implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    @Enumerated(EnumType.STRING)
    private TypeTransaction type; // REVENU ou DEPENSE

    private BigDecimal montant;
    private LocalDate dateTransaction;

    // Constructeurs
    public Finances() {}

    public Finances(String description, TypeTransaction type, BigDecimal montant, LocalDate dateTransaction) {
        this.description = description;
        this.type = type;
        this.montant = montant;
        this.dateTransaction = dateTransaction;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public TypeTransaction getType() { return type; }
    public void setType(TypeTransaction type) { this.type = type; }

    public BigDecimal getMontant() { return montant; }
    public void setMontant(BigDecimal montant) { this.montant = montant; }

    public LocalDate getDateTransaction() { return dateTransaction; }
    public void setDateTransaction(LocalDate dateTransaction) { this.dateTransaction = dateTransaction; }
}
