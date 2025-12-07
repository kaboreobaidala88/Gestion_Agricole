package com.gestion_agricole.services;

import com.gestion_agricole.dao.FinanceDAO;
import com.gestion_agricole.entities.Finances;
import com.gestion_agricole.entities.TypeTransaction;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

public class FinanceService {

    private final FinanceDAO financeDAO = new FinanceDAO();

    public Finances save(Finances transaction) {
        if (transaction.getMontant() == null || transaction.getMontant().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le montant de la transaction doit être positif.");
        }
        return financeDAO.save(transaction);
    }

    public List<Finances> findAll() {
        return financeDAO.findAll();
    }

    public Finances findById(Long id) {
        return financeDAO.findById(id);
    }

    public void delete(Long id) {
        financeDAO.delete(id);
    }

    public BigDecimal calculateTotal(TypeTransaction type) {
        BigDecimal result = financeDAO.calculateTotal(type);
        return result != null ? result.setScale(2, RoundingMode.HALF_UP) : BigDecimal.ZERO;
    }

    public BigDecimal calculateRevenuNet() {
        BigDecimal revenu = calculateTotal(TypeTransaction.REVENU);
        BigDecimal depense = calculateTotal(TypeTransaction.DEPENSE);
        return revenu.subtract(depense);
    }
}
