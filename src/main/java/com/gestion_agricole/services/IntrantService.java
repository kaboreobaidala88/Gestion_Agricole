package com.gestion_agricole.services;

import com.gestion_agricole.entities.Intrant;
import com.gestion_agricole.dao.IntrantDAO;

import java.math.BigDecimal;
import java.util.List;

public class IntrantService {

    private final IntrantDAO intrantDAO = new IntrantDAO();

    public List<Intrant> findAll() {
        return intrantDAO.findAll();
    }

    public Intrant findById(Long id) {
        return intrantDAO.findById(id);
    }

    public void save(Intrant intrant) {
        intrantDAO.save(intrant);
    }

    public void delete(Long id) {
        intrantDAO.delete(id);
    }

    //calcul du total des quantités
    public BigDecimal findTotalQuantite() {
        return findAll().stream()
                .map(Intrant::getQuantite) // getQuantite retourne BigDecimal
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    //les alertes de stock bas
    public List<Intrant> findIntrantsEnStockBas() {
        return findAll().stream()
                .filter(i -> i.getQuantite().compareTo(BigDecimal.valueOf(i.getSeuilAlerte())) < 0)
                .toList();
    }
}
