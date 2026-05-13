package logic;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Servicio {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
private int idServicio;
private String nombre_ser;
public Servicio() {
	super();
}
public Servicio(int idServicio, String nombre_ser) {
	super();
	this.idServicio = idServicio;
	this.nombre_ser = nombre_ser;
}

public int getIdServicio() {
	return idServicio;
}
public void setIdServicio(int idServicio) {
	this.idServicio = idServicio;
}
public String getNombre_ser() {
	return nombre_ser;
}
public void setNombre_ser(String nombre_ser) {
	this.nombre_ser = nombre_ser;
}




}
