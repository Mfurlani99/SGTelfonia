package logic;

import controller.ControladorPersistencia;

public class Controlador {

	ControladorPersistencia controlPersis = new ControladorPersistencia();

	public void guardarcli(String nombreC, String apellidoC, String telefonoC, String mailC) {
		Cliente cliente = new Cliente();
		
		cliente.setNombre(nombreC);
		cliente.setApellido(apellidoC);
		cliente.setMail(mailC);
		cliente.setTelefono(telefonoC);
		
		controlPersis.guardarc(cliente);
	}

	public void guardarserv(String servicio) {
		Servicio serv = new Servicio();
		
		serv.setNombre_ser(servicio);
		
		controlPersis.guardars(serv);
		
	}
	
	
}
