package com.gestion_agricole.services;

import com.gestion_agricole.dao.CultureDAO;
import com.gestion_agricole.entities.Culture;
import java.util.List;

public class CultureService {

    private final CultureDAO cultureDAO = new CultureDAO();

    public Culture save(Culture culture) {
        if (culture.getNom() == null || culture.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de la culture est obligatoire.");
        }
        return cultureDAO.save(culture);
    }

    public List<Culture> findAll() {
        return cultureDAO.findAll();
    }

    public Culture findById(Long id) {
        return cultureDAO.findById(id);
    }

    public void delete(Long id) {
        cultureDAO.delete(id);
    }

    public List<Culture> findCulturesEnCours() {
        return cultureDAO.findCulturesEnCours();
    }
}
