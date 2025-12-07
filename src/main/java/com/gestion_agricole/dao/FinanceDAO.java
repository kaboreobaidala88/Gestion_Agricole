package com.gestion_agricole.dao;

import com.gestion_agricole.entities.Finances;
import com.gestion_agricole.entities.TypeTransaction;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.List;

public class FinanceDAO {

    private static final EntityManagerFactory EMF = Persistence.createEntityManagerFactory("GestionAgricolePU");

    private EntityManager getEntityManager() {
        return EMF.createEntityManager();
    }

    public Finances save(Finances transaction) {
        EntityManager em = getEntityManager();
        em.getTransaction().begin();
        try {
            if (transaction.getId() == null) {
                em.persist(transaction);
            } else {
                transaction = em.merge(transaction);
            }
            em.getTransaction().commit();
            return transaction;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Finances> findAll() {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery("SELECT f FROM Finances f ORDER BY f.dateTransaction DESC", Finances.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Finances findById(Long id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Finances.class, id);
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = getEntityManager();
        em.getTransaction().begin();
        try {
            Finances transaction = em.find(Finances.class, id);
            if (transaction != null) em.remove(transaction);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public BigDecimal calculateTotal(TypeTransaction type) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<BigDecimal> query = em.createQuery(
                "SELECT SUM(f.montant) FROM Finances f WHERE f.type = :transactionType",
                BigDecimal.class);
            query.setParameter("transactionType", type);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
}
