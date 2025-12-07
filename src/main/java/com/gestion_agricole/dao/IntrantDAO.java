package com.gestion_agricole.dao;

import com.gestion_agricole.entities.Intrant;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class IntrantDAO {

    private static final EntityManagerFactory EMF = Persistence.createEntityManagerFactory("GestionAgricolePU");

    private EntityManager getEntityManager() {
        return EMF.createEntityManager();
    }

    public Intrant save(Intrant intrant) {
        EntityManager em = getEntityManager();
        em.getTransaction().begin();
        try {
            if (intrant.getId() == null) {
                em.persist(intrant);
            } else {
                intrant = em.merge(intrant);
            }
            em.getTransaction().commit();
            return intrant;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Intrant> findAll() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT i FROM Intrant i ORDER BY i.nom ASC", Intrant.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Intrant findById(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Intrant.class, id);
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = getEntityManager();
        em.getTransaction().begin();
        try {
            Intrant intrant = em.find(Intrant.class, id);
            if (intrant != null) {
                em.remove(intrant);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Intrant> findIntrantsEnStockBas() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Intrant> query = em.createQuery(
                "SELECT i FROM Intrant i WHERE i.quantite <= i.seuilAlerte", Intrant.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
