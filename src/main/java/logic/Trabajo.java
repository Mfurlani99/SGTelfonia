package logic;

import java.sql.Date;
import java.util.List;

public class Trabajo {
	private int idTrabajo ;
	private Cliente cliente ;
	private List<Servicio> servicios;
	private Date fecha ;
	private Float costo;
	private Boolean estado;
	public Trabajo() {
		super();
	}
	public Trabajo(int idTrabajo, Cliente cliente, List<Servicio> servicios, Date fecha, Float costo, Boolean estado) {
		super();
		this.idTrabajo = idTrabajo;
		this.cliente = cliente;
		this.servicios = servicios;
		this.fecha = fecha;
		this.costo = costo;
		this.estado = estado;
	}
	public int getIdTrabajo() {
		return idTrabajo;
	}
	public void setIdTrabajo(int idTrabajo) {
		this.idTrabajo = idTrabajo;
	}
	public Cliente getCliente() {
		return cliente;
	}
	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}
	public List<Servicio> getServicios() {
		return servicios;
	}
	public void setServicios(List<Servicio> servicios) {
		this.servicios = servicios;
	}
	public Date getFecha() {
		return fecha;
	}
	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}
	public Float getCosto() {
		return costo;
	}
	public void setCosto(Float costo) {
		this.costo = costo;
	}
	public Boolean getEstado() {
		return estado;
	}
	public void setEstado(Boolean estado) {
		this.estado = estado;
	}
	
	
	
}
