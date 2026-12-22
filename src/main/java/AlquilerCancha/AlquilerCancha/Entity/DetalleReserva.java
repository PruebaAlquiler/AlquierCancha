package AlquilerCancha.AlquilerCancha.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class DetalleReserva {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id_detalleReserva;

	private int cantidadPersonas;

	private String fecha;

	private String horaInicio;

	private String horaFin;

	private double precio;

	@ManyToOne
	@JoinColumn(name = "id_reserva")
	private Reserva reserva;

	@ManyToOne
	@JoinColumn(name = "id_cancha")
	private Cancha cancha;

	public DetalleReserva() {
		super();
	}

	public DetalleReserva(int id_detalleReserva, int cantidadPersonas, String fecha, String horaInicio, String horaFin, double precio, Reserva reserva, Cancha cancha) {
		super();
		this.id_detalleReserva = id_detalleReserva;
		this.cantidadPersonas = cantidadPersonas;
		this.fecha = fecha;
		this.horaInicio = horaInicio;
		this.horaFin = horaFin;
		this.precio = precio;
		this.reserva = reserva;
		this.cancha = cancha;
	}

	public int getId_detalleReserva() {
		return id_detalleReserva;
	}

	public void setId_detalleReserva(int id_detalleReserva) {
		this.id_detalleReserva = id_detalleReserva;
	}

	public int getCantidadPersonas() {
		return cantidadPersonas;
	}

	public void setCantidadPersonas(int cantidadPersonas) {
		this.cantidadPersonas = cantidadPersonas;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getHoraInicio() {
		return horaInicio;
	}

	public void setHoraInicio(String horaInicio) {
		this.horaInicio = horaInicio;
	}

	public String getHoraFin() {
		return horaFin;
	}

	public void setHoraFin(String horaFin) {
		this.horaFin = horaFin;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public Reserva getReserva() {
		return reserva;
	}

	public void setReserva(Reserva reserva) {
		this.reserva = reserva;
	}

	public Cancha getCancha() {
		return cancha;
	}

	public void setCancha(Cancha cancha) {
		this.cancha = cancha;
	}
}
