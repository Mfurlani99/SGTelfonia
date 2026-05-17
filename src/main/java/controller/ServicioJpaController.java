package controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import logic.Cliente;
import logic.JPAUtil;
import logic.Servicio;

import java.util.List;

public class ServicioJpaController {


    public ServicioJpaController() {
    }

    private EntityManager getEntityManager() {
        return JPAUtil.getEntityManager();
    }

    // 🔹 CREATE
    public void crear(Servicio servicio) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(servicio);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    // 🔹 UPDATE
    public void editar(Servicio servicio) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(servicio);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    // 🔹 DELETE
    public void eliminar(int id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Servicio servicio = em.find(Servicio.class, id);
            if (servicio != null) {
                em.remove(servicio);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    // 🔹 FIND BY ID
    public Servicio buscarServicio(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Servicio.class, id);
        } finally {
            em.close();
        }
    }

    // 🔹 FIND ALL
    public List<Servicio> listarServicio() {
        EntityManager em = getEntityManager();
        try {
            // 🔹 JPQL simple: trae todos los clientes
            TypedQuery<Servicio> query = em.createQuery(
                "SELECT c FROM Servicio s",
                Servicio.class
            );

            return query.getResultList(); // 👈 IMPORTANTE

        } finally {
            em.close();
        }
    }

    // 🔹 BUSCAR POR NOMBRE
    public List<Servicio> buscarPorNombre(String texto) {
        EntityManager em = getEntityManager();
        try {
        	TypedQuery<Servicio> query = em.createQuery(
        		   "SELECT s FROM Servicio s WHERE s.nombre LIKE :texto",
        		    Servicio.class
        		);
               
            query.setParameter("nombre", "%" + texto + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}