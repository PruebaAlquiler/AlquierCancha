package AlquilerCancha.AlquilerCancha.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Direccion {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_direccion;

	private String calle;

	private String numero_Calle;

	private String barrio;

	private String ciudad;

	@OneToMany(mappedBy = "direccion")
	private List<Cliente> clientes = new ArrayList<>();

	@OneToMany(mappedBy = "direccion")
	private List<Empleado> empleados = new ArrayList<>();

	public Direccion() {
		super();
	}

	public Direccion(int id_direccion, String calle, String numero_Calle, String barrio, String ciudad, List<Cliente> clientes, List<Empleado> empleados) {
		super();
		this.id_direccion = id_direccion;
		this.calle = calle;
		this.numero_Calle = numero_Calle;
		this.barrio = barrio;
		this.ciudad = ciudad;
		this.clientes = clientes;
		this.empleados = empleados;
	}

	public int getId_direccion() {
		return id_direccion;
	}

	public void setId_direccion(int id_direccion) {
		this.id_direccion = id_direccion;
	}

	public String getCalle() {
		return calle;
	}

	public void setCalle(String calle) {
		this.calle = calle;
	}

	public String getNumero_Calle() {
		return numero_Calle;
	}

	public void setNumero_Calle(String numero_Calle) {
		this.numero_Calle = numero_Calle;
	}

	public String getBarrio() {
		return barrio;
	}

	public void setBarrio(String barrio) {
		this.barrio = barrio;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public List<Cliente> getClientes() {
		return clientes;
	}

	public void setClientes(List<Cliente> clientes) {
		this.clientes = clientes;
	}

	public List<Empleado> getEmpleados() {
		return empleados;
	}

	public void setEmpleados(List<Empleado> empleados) {
		this.empleados = empleados;
	}
}
