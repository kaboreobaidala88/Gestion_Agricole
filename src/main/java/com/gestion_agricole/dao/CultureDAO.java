// les Dao permet l'encapsulation des tout les operation GRUD pour la creation, la lecture, le telechargement, et la suppression sur une entite ou modeles, il est reutilisable dans plusieur service ou controller
// ils donne un acces au requette SQL/et JPS

package com.gestion_agricole.dao;

import com.gestion_agricole.entities.Culture;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

public class CultureDAO {

    private static final EntityManagerFactory EMF = Persistence.createEntityManagerFactory("GestionAgricolePU");

    private EntityManager getEntityManager() {
        return EMF.createEntityManager();
    }

    public Culture save(Culture culture) {
        EntityManager em = getEntityManager();
        em.getTransaction().begin();
        try {
            if (culture.getId() == null) {
                em.persist(culture);
            } else {
                culture = em.merge(culture);
            }
            em.getTransaction().commit();
            return culture;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Culture> findAll() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT c FROM Culture c ORDER BY c.dateSemis DESC", Culture.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Culture findById(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Culture.class, id);
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = getEntityManager();
        em.getTransaction().begin();
        try {
            Culture culture = em.find(Culture.class, id);
            if (culture != null) em.remove(culture);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Culture> findCulturesEnCours() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                "SELECT c FROM Culture c WHERE c.statut IN ('En croissance', 'Planifiée', 'En cours')",
                Culture.class).getResultList();
        } finally {
            em.close();
        }
    }
}
