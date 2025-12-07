package com.gestion_agricole.services;

import com.gestion_agricole.dao.RecolteDAO;
import com.gestion_agricole.entities.Recolte;
import java.math.BigDecimal;
import java.util.List;

public class RecolteService {

    private final RecolteDAO recolteDAO = new RecolteDAO();

    public Recolte save(Recolte recolte) {
        if (recolte.getQuantite() == null || recolte.getQuantite().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("La quantité récoltée doit être positive.");
        }
        return recolteDAO.save(recolte);
    }

    public List<Recolte> findAll() {
        return recolteDAO.findAll();
    }

    public Recolte findById(Long id) {
        return recolteDAO.findById(id);
    }

    public void delete(Long id) {
        recolteDAO.delete(id);
    }
}
