package AlquilerCancha.AlquilerCancha.Service;

import java.util.List;

import AlquilerCancha.AlquilerCancha.Entity.Cliente;
import AlquilerCancha.AlquilerCancha.Entity.DetalleReserva;
import AlquilerCancha.AlquilerCancha.Entity.Empleado;
import AlquilerCancha.AlquilerCancha.Entity.Reserva;

public interface IReserva {

	String crearReserva(Cliente cliente, Empleado empleado, List<DetalleReserva> detalles);
	double calcularTotal(List<DetalleReserva> detalles);
	List<Reserva> listarReservas();
	Reserva buscarReserva(int id);
	String cambiarEstado(int id);
	String eliminarReserva(int id);
	int contarReservas();
}
