package logic;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
@Entity
public class Trabajo {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	private int idTrabajo ;
	@ManyToOne
	private Cliente cliente ;
	@ManyToMany
	private List<Servicio> servicios;
	private Date fecha ;
	private BigDecimal costo;
	@Enumerated(EnumType.STRING)
	private EstadoTrabajo estado;
	public Trabajo() {
		super();
	}
	public Trabajo(int idTrabajo, Cliente cliente, List<Servicio> servicios, Date fecha, BigDecimal costo, EstadoTrabajo estado) {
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
	public BigDecimal getCosto() {
		return costo;
	}
	public void setCosto(BigDecimal costo) {
		this.costo = costo;
	}
	public EstadoTrabajo getEstado() {
		return estado;
	}
	public void setEstado(EstadoTrabajo estado) {
		this.estado = estado;
	}
	
	
	
}
