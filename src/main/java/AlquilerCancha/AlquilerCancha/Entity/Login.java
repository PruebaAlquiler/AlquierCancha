package AlquilerCancha.AlquilerCancha.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;

@Entity
public class Login {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_login;

	private String usuario;

	private String contrasenia;

	@ManyToOne
	@JoinColumn(name = "id_rol")
	private Rol rol;

	@OneToOne(mappedBy = "login")
	private Empleado empleado;

	public Login() {
		super();
	}

	public Login(int id_login, String usuario, String contrasenia, Rol rol, Empleado empleado) {
		super();
		this.id_login = id_login;
		this.usuario = usuario;
		this.contrasenia = contrasenia;
		this.rol = rol;
		this.empleado = empleado;
	}

	public int getId_login() {
		return id_login;
	}

	public void setId_login(int id_login) {
		this.id_login = id_login;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	public String getContrasenia() {
		return contrasenia;
	}

	public void setContrasenia(String contrasenia) {
		this.contrasenia = contrasenia;
	}

	public Rol getRol() {
		return rol;
	}

	public void setRol(Rol rol) {
		this.rol = rol;
	}

	public Empleado getEmpleado() {
		return empleado;
	}

	public void setEmpleado(Empleado empleado) {
		this.empleado = empleado;
	}
}
