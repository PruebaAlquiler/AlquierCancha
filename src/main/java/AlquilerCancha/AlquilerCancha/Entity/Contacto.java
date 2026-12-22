package AlquilerCancha.AlquilerCancha.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class Contacto {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_contacto;

	private String telefono;

	private String correo;

	@OneToOne(mappedBy = "contacto")
	private Cliente cliente;

	@OneToOne(mappedBy = "contacto")
	private Empleado empleado;

	public Contacto() {
		super();
	}

	public Contacto(int id_contacto, String telefono, String correo, Cliente cliente, Empleado empleado) {
		super();
		this.id_contacto = id_contacto;
		this.telefono = telefono;
		this.correo = correo;
		this.cliente = cliente;
		this.empleado = empleado;
	}

	public int getId_contacto() {
		return id_contacto;
	}

	public void setId_contacto(int id_contacto) {
		this.id_contacto = id_contacto;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getCorreo() {
		return correo;
	}

	public void setCorreo(String correo) {
		this.correo = correo;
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
}
