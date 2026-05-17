package controller;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;
import logic.Cliente;
import logic.JPAUtil;

import java.util.List;

public class ClientejpaController {


    public ClientejpaController() {
    }

    private EntityManager getEntityManager() {
        return JPAUtil.getEntityManager();
    }

    // 🔹 CREATE
    public void crear(Cliente cliente) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(cliente);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    // 🔹 UPDATE
    public void editar(Cliente cliente) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(cliente);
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

            // 🔍 1. Buscar la entidad en la base
            Cliente cliente = em.find(Cliente.class, id);

            // ⚠️ 2. Verificar que exista
            if (cliente != null) {

                // 🗑️ 3. Eliminar la entidad
                em.remove(cliente);
            }

            em.getTransaction().commit();

        } catch (Exception e) {

            // 🔥 rollback si falla
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    // 🔹 FIND BY ID
    public Cliente buscarCliente(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Cliente.class, id);
        } finally {
            em.close();
        }
    }

    // 🔹 FIND ALL
    public List<Cliente> listarClientes() {
        EntityManager em = getEntityManager();
        try {
            // 🔹 JPQL simple: trae todos los clientes
            TypedQuery<Cliente> query = em.createQuery(
                "SELECT c FROM Cliente c",
                Cliente.class
            );

            return query.getResultList(); // 👈 IMPORTANTE

        } finally {
            em.close();
        }
    }

    // 🔹 FIND BY NOMBRE (extra útil)
    public List<Cliente> buscarPorNombre(String texto) {
        EntityManager em = getEntityManager();
        try {
        	TypedQuery<Cliente> query = em.createQuery(
        		    "SELECT c FROM Cliente c WHERE c.nombre LIKE :texto OR c.apellido LIKE :texto",
        		    Cliente.class
        		);
               
            query.setParameter("nombre", "%" + texto + "%");
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    
}