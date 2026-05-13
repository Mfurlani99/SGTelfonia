package controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import logic.Servicio;

import java.util.List;

public class ServicioJpaController {

    private EntityManagerFactory emf = null;

    public ServicioJpaController() {
        this.emf = Persistence.createEntityManagerFactory("telefoniaPU");
    }

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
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
    public List<Servicio> listarServicios() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Servicio> query =
                em.createQuery("SELECT s FROM Servicio s", Servicio.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // 🔹 BUSCAR POR NOMBRE
    public List<Servicio> buscarPorNombre(String nombre) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Servicio> query =
                em.createQuery("SELECT s FROM Servicio s WHERE s.nombre LIKE :nombre", Servicio.class);
            query.setParameter("nombre", "%" + nombre + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}