package AlquilerCancha.AlquilerCancha.Service;

import java.util.List;

import AlquilerCancha.AlquilerCancha.Entity.DetalleReserva;

public interface IDetalleReserva {

	// Valida y agrega el detalle a la lista temporal de la reserva. Devuelve un mensaje
	String agregarDetalle(int idCancha, String fecha, String horaInicio, String horaFin, int personas, List<DetalleReserva> detalles);
	void quitarDetalle(List<DetalleReserva> detalles, int idCancha, String fecha, String horaInicio, String horaFin);
	List<DetalleReserva> listarDetallesPorReserva(int idReserva);
}
