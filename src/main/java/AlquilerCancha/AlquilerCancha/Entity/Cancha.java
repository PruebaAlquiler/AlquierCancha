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
public class Cancha {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_cancha;

	private String nombre;

	private Double precio;

	@ManyToOne
	@JoinColumn(name = "id_estado")
	private Estado estado;

	@ManyToOne
	@JoinColumn(name = "id_tipo")
	private TipoCancha tipo;

	@ManyToOne
	@JoinColumn(name = "id_superficie")
	private SuperficieCancha superficie;

	@OneToMany(mappedBy = "cancha")
	private List<DetalleReserva> detalles = new ArrayList<>();

	public Cancha() {
		super();
	}

	public Cancha(int id_cancha, String nombre, Double precio, Estado estado, TipoCancha tipo, SuperficieCancha superficie, List<DetalleReserva> detalles) {
		super();
		this.id_cancha = id_cancha;
		this.nombre = nombre;
		this.precio = precio;
		this.estado = estado;
		this.tipo = tipo;
		this.superficie = superficie;
		this.detalles = detalles;
	}

	public int getId_cancha() {
		return id_cancha;
	}

	public void setId_cancha(int id_cancha) {
		this.id_cancha = id_cancha;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}

	public Estado getEstado() {
		return estado;
	}

	public void setEstado(Estado estado) {
		this.estado = estado;
	}

	public TipoCancha getTipo() {
		return tipo;
	}

	public void setTipo(TipoCancha tipo) {
		this.tipo = tipo;
	}

	public SuperficieCancha getSuperficie() {
		return superficie;
	}

	public void setSuperficie(SuperficieCancha superficie) {
		this.superficie = superficie;
	}

	public List<DetalleReserva> getDetalles() {
		return detalles;
	}

	public void setDetalles(List<DetalleReserva> detalles) {
		this.detalles = detalles;
	}
}
