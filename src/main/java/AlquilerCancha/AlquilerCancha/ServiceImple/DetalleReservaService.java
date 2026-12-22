package AlquilerCancha.AlquilerCancha.ServiceImple;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import AlquilerCancha.AlquilerCancha.Entity.Cancha;
import AlquilerCancha.AlquilerCancha.Entity.DetalleReserva;
import AlquilerCancha.AlquilerCancha.Entity.Reserva;
import AlquilerCancha.AlquilerCancha.Repository.ICanchaRepository;
import AlquilerCancha.AlquilerCancha.Repository.IDetalleReservaRepository;
import AlquilerCancha.AlquilerCancha.Repository.IReservaRepository;
import AlquilerCancha.AlquilerCancha.Service.IDetalleReserva;

@Service
public class DetalleReservaService implements IDetalleReserva {

	@Autowired
	private IDetalleReservaRepository detalleRepo;

	@Autowired
	private ICanchaRepository canchaRepo;

	@Autowired
	private IReservaRepository reservaRepo;

	@Override
	public String agregarDetalle(int idCancha, String fecha, String horaInicio, String horaFin, int personas,
			List<DetalleReserva> detalles) {

		// las fechas y horas se guardan como String, solo se convierten para comparar
		if (LocalDate.parse(fecha).isBefore(LocalDate.now())) {
			return "La fecha no puede ser anterior a hoy";
		}

		LocalTime inicio = LocalTime.parse(horaInicio);
		LocalTime fin = LocalTime.parse(horaFin);

		if (!fin.isAfter(inicio)) {
			return "El horario final debe ser mayor al inicial";
		}

		Cancha cancha = canchaRepo.findById(idCancha).orElse(null);

		if (cancha == null || cancha.getTipo() == null) {
			return "No se pudo obtener la cancha seleccionada";
		}

		if (personas > cancha.getTipo().getCapacidad()) {
			return "La cantidad de personas excede la capacidad de la cancha (" + cancha.getTipo().getCapacidad() + ")";
		}

		// horario ocupado en la base de datos
		if (this.existeHorarioOcupado(cancha, fecha, inicio, fin)) {
			return "Ese horario ya está reservado para esa cancha en esa fecha";
		}

		// horario repetido o superpuesto con otro de esta misma reserva
		for (DetalleReserva d : detalles) {
			if (d.getCancha().getId_cancha() == idCancha && d.getFecha().equals(fecha)
					&& inicio.isBefore(LocalTime.parse(d.getHoraFin()))
					&& fin.isAfter(LocalTime.parse(d.getHoraInicio()))) {
				return "Ese horario ya fue agregado a esta reserva";
			}
		}

		int horas = this.calcularHoras(inicio, fin);
		if (horas <= 0) {
			horas = 1;
		}

		DetalleReserva detalle = new DetalleReserva();
		detalle.setCancha(cancha);
		detalle.setFecha(fecha);
		detalle.setHoraInicio(horaInicio);
		detalle.setHoraFin(horaFin);
		detalle.setCantidadPersonas(personas);
		detalle.setPrecio(horas * cancha.getPrecio());

		detalles.add(detalle);

		return "Cancha agregada a la reserva";
	}

	@Override
	public void quitarDetalle(List<DetalleReserva> detalles, int idCancha, String fecha, String horaInicio,
			String horaFin) {

		for (int i = 0; i < detalles.size(); i++) {
			DetalleReserva d = detalles.get(i);
			if (d.getCancha().getId_cancha() == idCancha && d.getFecha().equals(fecha)
					&& d.getHoraInicio().equals(horaInicio) && d.getHoraFin().equals(horaFin)) {
				detalles.remove(i);
				break;
			}
		}
	}

	@Override
	public List<DetalleReserva> listarDetallesPorReserva(int idReserva) {

		Reserva reserva = reservaRepo.findById(idReserva).orElse(null);

		return detalleRepo.findByReserva(reserva);
	}

	// ---------- metodos auxiliares ----------
	private int calcularHoras(LocalTime inicio, LocalTime fin) {
		int horas = fin.getHour() - inicio.getHour();
		if (fin.getMinute() > inicio.getMinute()) {
			horas++;
		}
		return horas;
	}

	private boolean existeHorarioOcupado(Cancha cancha, String fecha, LocalTime inicio, LocalTime fin) {

		List<DetalleReserva> delDia = detalleRepo.findByCanchaAndFecha(cancha, fecha);

		for (DetalleReserva d : delDia) {
			// solapamiento: (inicio < finExistente) && (fin > inicioExistente)
			if (inicio.isBefore(LocalTime.parse(d.getHoraFin())) && fin.isAfter(LocalTime.parse(d.getHoraInicio()))) {
				return true;
			}
		}
		return false;
	}
}
