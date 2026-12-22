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
import jakarta.persistence.OneToOne;

@Entity
public class Cliente {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_cliente;

	private String nombre;

	private String apellido;

	private String dni;

	private String fecha_Nacimiento;

	private String profecion;

	private Double saldo;

	@ManyToOne
	@JoinColumn(name = "id_direccion")
	private Direccion direccion;

	@OneToOne
	@JoinColumn(name = "id_contacto")
	private Contacto contacto;

	@OneToMany(mappedBy = "cliente")
	private List<Reserva> reservas = new ArrayList<>();

	public Cliente() {
		super();
	}

	public Cliente(int id_cliente, String nombre, String apellido, String dni, String fecha_Nacimiento, String profecion, Double saldo, Direccion direccion, Contacto contacto, List<Reserva> reservas) {
		super();
		this.id_cliente = id_cliente;
		this.nombre = nombre;
		this.apellido = apellido;
		this.dni = dni;
		this.fecha_Nacimiento = fecha_Nacimiento;
		this.profecion = profecion;
		this.saldo = saldo;
		this.direccion = direccion;
		this.contacto = contacto;
		this.reservas = reservas;
	}

	public int getId_cliente() {
		return id_cliente;
	}

	public void setId_cliente(int id_cliente) {
		this.id_cliente = id_cliente;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getDni() {
		return dni;
	}

	public void setDni(String dni) {
		this.dni = dni;
	}

	public String getFecha_Nacimiento() {
		return fecha_Nacimiento;
	}

	public void setFecha_Nacimiento(String fecha_Nacimiento) {
		this.fecha_Nacimiento = fecha_Nacimiento;
	}

	public String getProfecion() {
		return profecion;
	}

	public void setProfecion(String profecion) {
		this.profecion = profecion;
	}

	public Double getSaldo() {
		return saldo;
	}

	public void setSaldo(Double saldo) {
		this.saldo = saldo;
	}

	public Direccion getDireccion() {
		return direccion;
	}

	public void setDireccion(Direccion direccion) {
		this.direccion = direccion;
	}

	public Contacto getContacto() {
		return contacto;
	}

	public void setContacto(Contacto contacto) {
		this.contacto = contacto;
	}

	public List<Reserva> getReservas() {
		return reservas;
	}

	public void setReservas(List<Reserva> reservas) {
		this.reservas = reservas;
	}
}
