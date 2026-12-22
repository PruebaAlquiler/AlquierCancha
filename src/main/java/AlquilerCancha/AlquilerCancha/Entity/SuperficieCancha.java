package AlquilerCancha.AlquilerCancha.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class SuperficieCancha {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_superficie;

	private String nombre;

	@OneToMany(mappedBy = "superficie")
	private List<Cancha> canchas = new ArrayList<>();

	public SuperficieCancha() {
		super();
	}

	public SuperficieCancha(int id_superficie, String nombre, List<Cancha> canchas) {
		super();
		this.id_superficie = id_superficie;
		this.nombre = nombre;
		this.canchas = canchas;
	}

	public int getId_superficie() {
		return id_superficie;
	}

	public void setId_superficie(int id_superficie) {
		this.id_superficie = id_superficie;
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
}
