package AlquilerCancha.AlquilerCancha.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Rol {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_rol;

	private String nombre;

	@OneToMany(mappedBy = "rol")
	private List<Login> logins = new ArrayList<>();

	public Rol() {
		super();
	}

	public Rol(int id_rol, String nombre, List<Login> logins) {
		super();
		this.id_rol = id_rol;
		this.nombre = nombre;
		this.logins = logins;
	}

	public int getId_rol() {
		return id_rol;
	}

	public void setId_rol(int id_rol) {
		this.id_rol = id_rol;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<Login> getLogins() {
		return logins;
	}

	public void setLogins(List<Login> logins) {
		this.logins = logins;
	}
}
