package com.gestion_agricole.services;

import com.gestion_agricole.dao.TravailAgricoleDAO;
import com.gestion_agricole.entities.TravailAgricole;
import java.math.BigDecimal;
import java.util.List;

public class TravailAgricoleService {

    private final TravailAgricoleDAO travailDAO = new TravailAgricoleDAO();

    public TravailAgricole save(TravailAgricole travail) {
        if (travail.getDescription() == null || travail.getDescription().trim().isEmpty()) {
            throw new IllegalArgumentException("La description du travail est obligatoire.");
        }
        if (travail.getCout() == null || travail.getCout().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le coût doit être positif.");
        }
        return travailDAO.save(travail);
    }

    public List<TravailAgricole> findAll() {
        return travailDAO.findAll();
    }

    public TravailAgricole findById(Long id) {
        return travailDAO.findById(id);
    }

    public void delete(Long id) {
        travailDAO.delete(id);
    }
}
