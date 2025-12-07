package com.gestion_agricole.dao;

import com.gestion_agricole.entities.Recolte;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class RecolteDAO {

    private final EntityManagerFactory emf = Persistence.createEntityManagerFactory("GestionAgricolePU");

    public Recolte save(Recolte recolte) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            if (recolte.getId() == null) {
                em.persist(recolte);
            } else {
                recolte = em.merge(recolte);
            }
            em.getTransaction().commit();
            return recolte;
        } finally {
            em.close();
        }
    }

    public List<Recolte> findAll() {
        EntityManager em = emf.createEntityManager();
        try {
            return em.createQuery("SELECT r FROM Recolte r", Recolte.class).getResultList();
        } finally {
            em.close();
        }
    }

    public Recolte findById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Recolte.class, id);
        } finally {
            em.close();
        }
    }

    public void delete(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Recolte recolte = em.find(Recolte.class, id);
            if (recolte != null) {
                em.remove(recolte);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }
}
