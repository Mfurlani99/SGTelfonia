package controller;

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
	
	

}
