package controller;

import jakarta.persistence.*;
import logic.Trabajo;
import logic.Cliente;
import logic.Servicio;

import java.util.List;

public class TrabajoJpaController {

    private EntityManagerFactory emf = null;

    public TrabajoJpaController() {
        this.emf = Persistence.createEntityManagerFactory("telefoniaPU");
    }

    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // 🔹 CREATE
    public void crear(Trabajo trabajo) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();

            // 🔥 asegurar referencias gestionadas
            Cliente cliente = em.find(Cliente.class, trabajo.getCliente().getIdCliente());
            trabajo.setCliente(cliente);

            // 🔥 asegurar servicios gestionados
            List<Servicio> servicios = trabajo.getServicios();
            for (int i = 0; i < servicios.size(); i++) {
                Servicio s = em.find(Servicio.class, servicios.get(i).getIdServicio());
                servicios.set(i, s);
            }

            em.persist(trabajo);
            em.getTransaction().commit();

        } finally {
            em.close();
        }
    }

    // 🔹 UPDATE
    public void editar(Trabajo trabajo) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(trabajo);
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
            Trabajo trabajo = em.find(Trabajo.class, id);
            if (trabajo != null) {
                em.remove(trabajo);
            }
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    // 🔹 FIND BY ID
    public Trabajo buscarTrabajo(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Trabajo.class, id);
        } finally {
            em.close();
        }
    }

    // 🔹 FIND ALL
    public List<Trabajo> listarTrabajos() {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Trabajo> query =
                em.createQuery("SELECT t FROM Trabajo t", Trabajo.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // 🔹 TRABAJOS POR CLIENTE
    public List<Trabajo> buscarPorCliente(int idCliente) {
        EntityManager em = getEntityManager();
        try {
            TypedQuery<Trabajo> query =
                em.createQuery(
                    "SELECT t FROM Trabajo t WHERE t.cliente.idCliente = :idCliente",
                    Trabajo.class
                );
            query.setParameter("idCliente", idCliente);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}