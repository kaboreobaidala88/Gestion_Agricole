package com.gestion_agricole.dao;

import com.gestion_agricole.entities.TravailAgricole;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

public class TravailAgricoleDAO {

    private static final EntityManagerFactory EMF = Persistence.createEntityManagerFactory("GestionAgricolePU");

    private EntityManager getEntityManager() {
        return EMF.createEntityManager();
    }

    public TravailAgricole save(TravailAgricole travail) {
        EntityManager em = getEntityManager();
        em.getTransaction().begin();
        try {
            if (travail.getId() == null) {
                em.persist(travail);
            } else {
                travail = em.merge(travail);
            }
            em.getTransaction().commit();
            return travail;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<TravailAgricole> findAll() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT t FROM TravailAgricole t ORDER BY t.dateTravail DESC", TravailAgricole.class).getResultList();
        } finally {
            em.close();
        }
    }

    public TravailAgricole findById(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(TravailAgricole.class, id);
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = getEntityManager();
        em.getTransaction().begin();
        try {
            TravailAgricole travail = em.find(TravailAgricole.class, id);
            if (travail != null) em.remove(travail);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
