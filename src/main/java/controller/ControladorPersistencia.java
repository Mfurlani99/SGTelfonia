package controller;

import java.util.List;

import javax.swing.JComboBox;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import logic.Cliente;
import logic.Servicio;

public class ControladorPersistencia {
	
	ClientejpaController clientejpa = new ClientejpaController();
	ServicioJpaController serviciojpa = new ServicioJpaController();
	TrabajoJpaController trabajojpa =  new TrabajoJpaController();
	public void guardarc(Cliente cliente) {
	
	clientejpa.crear(cliente);
		
	}
	public void guardars(Servicio serv) {
		
		serviciojpa.crear(serv);
		
	}
	
	private EntityManagerFactory emf = Persistence.createEntityManagerFactory("telefoniaPU");

    public List<Cliente> obtenerClientes() {

        EntityManager em = emf.createEntityManager();

        try {
            // 🔥 JPQL (no es SQL)
            // trabaja con clases, no con tablas
            return em.createQuery("SELECT c FROM Cliente c", Cliente.class)
                     .getResultList();

        } finally {
            em.close(); // 👈 SIEMPRE cerrar
        }
    }
    
    
    public List<Servicio> obtenerServicios() {

        EntityManager em = emf.createEntityManager();

        try {
            // 🔥 JPQL (no es SQL)
            // trabaja con clases, no con tablas
            return em.createQuery("SELECT s FROM Servicio s", Servicio.class)
                     .getResultList();

        } finally {
            em.close(); // 👈 SIEMPRE cerrar
        }
    }
    
    public void cargarClientes(JComboBox<Cliente> combo) {

        combo.removeAllItems(); // limpia

        List<Cliente> clientes = clientejpa.listarClientes();

        for (Cliente c : clientes) {
            combo.addItem(c); // 👈 agrega objetos
        }
    }
    public List<Cliente> buscarClientes(String texto) {
        return clientejpa.buscarPorNombre(texto);
    }
    
    
    
    public void cargarServicios(JComboBox<Servicio> combo) {

        combo.removeAllItems(); // limpia

        List<Servicio> servicio = serviciojpa.listarServicio();

        for (Servicio s : servicio) {
            combo.addItem(s); // 👈 agrega objetos
        }
    }
    public List<Servicio> buscarServicios(String texto) {
        return serviciojpa.buscarPorNombre(texto);
    }
}
