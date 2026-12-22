package AlquilerCancha.AlquilerCancha.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Estado {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_estado;

	private String nombre;

	@OneToMany(mappedBy = "estado")
	private List<Cancha> canchas = new ArrayList<>();

	@OneToMany(mappedBy = "estado")
	private List<Empleado> empleados = new ArrayList<>();

	@OneToMany(mappedBy = "estado")
	private List<Reserva> reservas = new ArrayList<>();

	public Estado() {
		super();
	}

	public Estado(int id_estado, String nombre, List<Cancha> canchas, List<Empleado> empleados, List<Reserva> reservas) {
		super();
		this.id_estado = id_estado;
		this.nombre = nombre;
		this.canchas = canchas;
		this.empleados = empleados;
		this.reservas = reservas;
	}

	public int getId_estado() {
		return id_estado;
	}

	public void setId_estado(int id_estado) {
		this.id_estado = id_estado;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<Cancha> getCanchas() {
		return canchas;
	}

	public void setCanchas(List<Cancha> canchas) {
		this.canchas = canchas;
	}

	public List<Empleado> getEmpleados() {
		return empleados;
	}

	public void setEmpleados(List<Empleado> empleados) {
		this.empleados = empleados;
	}

	public List<Reserva> getReservas() {
		return reservas;
	}

	public void setReservas(List<Reserva> reservas) {
		this.reservas = reservas;
	}
}
