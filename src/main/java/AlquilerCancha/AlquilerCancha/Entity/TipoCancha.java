package AlquilerCancha.AlquilerCancha.Entity;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class TipoCancha {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_tipo;

	private String nombre;

	private Integer capacidad;

	@OneToMany(mappedBy = "tipo")
	private List<Cancha> canchas = new ArrayList<>();

	public TipoCancha() {
		super();
	}

	public TipoCancha(int id_tipo, String nombre, Integer capacidad, List<Cancha> canchas) {
		super();
		this.id_tipo = id_tipo;
		this.nombre = nombre;
		this.capacidad = capacidad;
		this.canchas = canchas;
	}

	public int getId_tipo() {
		return id_tipo;
	}

	public void setId_tipo(int id_tipo) {
		this.id_tipo = id_tipo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Integer getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(Integer capacidad) {
		this.capacidad = capacidad;
	}

	public List<Cancha> getCanchas() {
		return canchas;
	}

	public void setCanchas(List<Cancha> canchas) {
		this.canchas = canchas;
	}
}
