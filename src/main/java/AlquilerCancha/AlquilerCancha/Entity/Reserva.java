package AlquilerCancha.AlquilerCancha.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Reserva {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_reserva;

	private String fechareserva;

	private Double total;

	@ManyToOne
	@JoinColumn(name = "id_estado")
	private Estado estado;

	@ManyToOne
	@JoinColumn(name = "id_cliente")
	private Cliente cliente;

	@ManyToOne
	@JoinColumn(name = "id_empleado")
	private Empleado empleado;

	@OneToMany(mappedBy = "reserva")
	private List<DetalleReserva> detalles = new ArrayList<>();

	public Reserva() {
		super();
	}

	public Reserva(int id_reserva, String fechareserva, Double total, Estado estado, Cliente cliente, Empleado empleado, List<DetalleReserva> detalles) {
		super();
		this.id_reserva = id_reserva;
		this.fechareserva = fechareserva;
		this.total = total;
		this.estado = estado;
		this.cliente = cliente;
		this.empleado = empleado;
		this.detalles = detalles;
	}

	public int getId_reserva() {
		return id_reserva;
	}

	public void setId_reserva(int id_reserva) {
		this.id_reserva = id_reserva;
	}

	public String getFechareserva() {
		return fechareserva;
	}

	public void setFechareserva(String fechareserva) {
		this.fechareserva = fechareserva;
	}

	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	public Estado getEstado() {
		return estado;
	}

	public void setEstado(Estado estado) {
		this.estado = estado;
	}

	public Cliente getCliente() {
		return cliente;
	}

	public void setCliente(Cliente cliente) {
		this.cliente = cliente;
	}

	public Empleado getEmpleado() {
		return empleado;
	}

	public void setEmpleado(Empleado empleado) {
		this.empleado = empleado;
	}

	public List<DetalleReserva> getDetalles() {
		return detalles;
	}

	public void setDetalles(List<DetalleReserva> detalles) {
		this.detalles = detalles;
	}
}
