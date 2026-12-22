package AlquilerCancha.AlquilerCancha.ServiceImple;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import AlquilerCancha.AlquilerCancha.Entity.Cliente;
import AlquilerCancha.AlquilerCancha.Entity.DetalleReserva;
import AlquilerCancha.AlquilerCancha.Entity.Empleado;
import AlquilerCancha.AlquilerCancha.Entity.Estado;
import AlquilerCancha.AlquilerCancha.Entity.Reserva;
import AlquilerCancha.AlquilerCancha.Repository.IClienteRepository;
import AlquilerCancha.AlquilerCancha.Repository.IDetalleReservaRepository;
import AlquilerCancha.AlquilerCancha.Repository.IEmpleadoRepository;
import AlquilerCancha.AlquilerCancha.Repository.IEstadoRepository;
import AlquilerCancha.AlquilerCancha.Repository.IReservaRepository;
import AlquilerCancha.AlquilerCancha.Service.IReserva;

@Service
public class ReservaService implements IReserva {

	@Autowired
	private IReservaRepository reservaRepo;

	@Autowired
	private IDetalleReservaRepository detalleRepo;

	@Autowired
	private IClienteRepository clienteRepo;

	@Autowired
	private IEmpleadoRepository empleadoRepo;

	@Autowired
	private IEstadoRepository estadoRepo;

	@Override
	public String crearReserva(Cliente cliente, Empleado empleado, List<DetalleReserva> detalles) {

		if (detalles == null || detalles.isEmpty()) {
			return "Agregá al menos una cancha a la reserva";
		}

		// se vuelve a buscar el cliente para trabajar con el saldo actual de la base de datos
		Cliente clienteActual = clienteRepo.findById(cliente.getId_cliente()).orElse(null);
		Empleado empleadoActual = empleadoRepo.findById(empleado.getId_empleado()).orElse(null);

		if (clienteActual == null || empleadoActual == null) {
			return "No se encontró el cliente o el empleado";
		}

		double total = this.calcularTotal(detalles);
		double saldo = clienteActual.getSaldo() == null ? 0 : clienteActual.getSaldo();

		if (saldo < total) {
			return "Saldo insuficiente";
		}

		Reserva reserva = new Reserva();
		reserva.setFechareserva(LocalDate.now().toString());
		reserva.setEstado(this.buscarOCrearEstado("Confirmada"));
		reserva.setTotal(total);
		reserva.setCliente(clienteActual);
		reserva.setEmpleado(empleadoActual);
		reserva = reservaRepo.save(reserva);

		for (DetalleReserva d : detalles) {
			DetalleReserva detalle = new DetalleReserva();
			detalle.setReserva(reserva);
			detalle.setCancha(d.getCancha());
			detalle.setFecha(d.getFecha());
			detalle.setHoraInicio(d.getHoraInicio());
			detalle.setHoraFin(d.getHoraFin());
			detalle.setCantidadPersonas(d.getCantidadPersonas());
			detalle.setPrecio(d.getPrecio());
			detalleRepo.save(detalle);
		}

		// se descuenta el total del saldo del cliente
		clienteActual.setSaldo(saldo - total);
		clienteRepo.save(clienteActual);

		return "Reserva confirmada correctamente";
	}

	@Override
	public double calcularTotal(List<DetalleReserva> detalles) {

		double total = 0;

		if (detalles != null) {
			for (DetalleReserva d : detalles) {
				total += d.getPrecio();
			}
		}
		return total;
	}

	@Override
	public List<Reserva> listarReservas() {
		return reservaRepo.findAll();
	}

	@Override
	public Reserva buscarReserva(int id) {
		return reservaRepo.findById(id).orElse(null);
	}

	@Override
	public String cambiarEstado(int id) {

		Reserva reserva = this.buscarReserva(id);

		if (reserva == null) {
			return "La reserva no existe";
		}

		String nuevo = "Confirmada".equals(reserva.getEstado().getNombre()) ? "Desactivada" : "Confirmada";
		reserva.setEstado(this.buscarOCrearEstado(nuevo));
		reservaRepo.save(reserva);

		return "La reserva quedó " + nuevo;
	}

	@Override
	public String eliminarReserva(int id) {

		Reserva reserva = this.buscarReserva(id);

		if (reserva == null) {
			return "La reserva no existe";
		}

		detalleRepo.deleteAll(detalleRepo.findByReserva(reserva));
		reservaRepo.delete(reserva);

		return "Reserva eliminada";
	}

	@Override
	public int contarReservas() {
		return (int) reservaRepo.count();
	}

	// ---------- si no existe, lo crea ----------
	private Estado buscarOCrearEstado(String nombre) {

		Estado estado = estadoRepo.findByNombre(nombre);

		if (estado == null) {
			estado = new Estado();
			estado.setNombre(nombre);
			estado = estadoRepo.save(estado);
		}
		return estado;
	}
}
