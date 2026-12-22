package AlquilerCancha.AlquilerCancha.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import AlquilerCancha.AlquilerCancha.Entity.Cliente;
import AlquilerCancha.AlquilerCancha.Entity.DetalleReserva;
import AlquilerCancha.AlquilerCancha.Entity.Empleado;
import AlquilerCancha.AlquilerCancha.Entity.Reserva;
import AlquilerCancha.AlquilerCancha.Service.ICancha;
import AlquilerCancha.AlquilerCancha.Service.ICliente;
import AlquilerCancha.AlquilerCancha.Service.IDetalleReserva;
import AlquilerCancha.AlquilerCancha.Service.IReserva;
import jakarta.servlet.http.HttpSession;

@Controller
public class ReservaController {

	@Autowired
	IReserva reservaServ;

	@Autowired
	IDetalleReserva detalleServ;

	@Autowired
	ICliente clienteServ;

	@Autowired
	ICancha canchaServ;

	// Pagina unica: se arma la reserva (cliente + canchas) y, debajo, la lista de reservas.
	// La reserva se va guardando en la session y recien se graba en la base al confirmarla
	@GetMapping("/reserva/formulario")
	public String formularioReserva(HttpSession session, Model model) {

		if (session.getAttribute("empleadologueado") == null) {
			return "redirect:/login";
		}

		List<DetalleReserva> detalles = (List<DetalleReserva>) session.getAttribute("detallesReserva");
		if (detalles == null) {
			detalles = new ArrayList<>();
		}

		model.addAttribute("listaCanchas", canchaServ.listarCanchasHabilitadas());
		model.addAttribute("clienteReserva", session.getAttribute("clienteReserva"));
		model.addAttribute("detalles", detalles);
		model.addAttribute("total", reservaServ.calcularTotal(detalles));
		model.addAttribute("listaReservas", reservaServ.listarReservas());

		return "Reserva/ControlReserva";
	}

	@PostMapping("/reserva/buscarCliente")
	public String buscarClienteReserva(@RequestParam("dni") String dni, HttpSession session,
			RedirectAttributes redirect) {

		Cliente cliente = clienteServ.buscarClientePorDni(dni);

		if (cliente == null) {
			redirect.addFlashAttribute("mensaje", "No existe un cliente con ese DNI");
		} else {
			session.setAttribute("clienteReserva", cliente);
		}

		return "redirect:/reserva/formulario";
	}

	@PostMapping("/reserva/agregarDetalle")
	public String agregarDetalle(@RequestParam("idCancha") int idCancha, @RequestParam("fechaUso") String fechaUso,
			@RequestParam("horaInicio") String horaInicio, @RequestParam("horaFin") String horaFin,
			@RequestParam("personas") int personas, HttpSession session, RedirectAttributes redirect) {

		if (session.getAttribute("empleadologueado") == null) {
			return "redirect:/login";
		}

		if (session.getAttribute("clienteReserva") == null) {
			redirect.addFlashAttribute("mensaje", "Primero buscá un cliente por DNI");
			return "redirect:/reserva/formulario";
		}

		List<DetalleReserva> detalles = (List<DetalleReserva>) session.getAttribute("detallesReserva");
		if (detalles == null) {
			detalles = new ArrayList<>();
		}

		redirect.addFlashAttribute("mensaje",
				detalleServ.agregarDetalle(idCancha, fechaUso, horaInicio, horaFin, personas, detalles));

		session.setAttribute("detallesReserva", detalles);

		return "redirect:/reserva/formulario";
	}

	@PostMapping("/reserva/quitarDetalle")
	public String quitarDetalle(@RequestParam("idCancha") int idCancha, @RequestParam("fecha") String fecha,
			@RequestParam("horaInicio") String horaInicio, @RequestParam("horaFin") String horaFin,
			HttpSession session) {

		List<DetalleReserva> detalles = (List<DetalleReserva>) session.getAttribute("detallesReserva");

		if (detalles != null) {
			detalleServ.quitarDetalle(detalles, idCancha, fecha, horaInicio, horaFin);
		}

		return "redirect:/reserva/formulario";
	}

	@GetMapping("/reserva/cancelar")
	public String cancelarReserva(HttpSession session, RedirectAttributes redirect) {

		session.removeAttribute("clienteReserva");
		session.removeAttribute("detallesReserva");

		redirect.addFlashAttribute("mensaje", "Reserva descartada");

		return "redirect:/reserva/formulario";
	}

	@PostMapping("/reserva/finalizar")
	public String finalizarReserva(HttpSession session, RedirectAttributes redirect) {

		Empleado empleado = (Empleado) session.getAttribute("empleadologueado");
		Cliente cliente = (Cliente) session.getAttribute("clienteReserva");
		List<DetalleReserva> detalles = (List<DetalleReserva>) session.getAttribute("detallesReserva");

		if (empleado == null) {
			return "redirect:/login";
		}

		if (cliente == null || detalles == null || detalles.isEmpty()) {
			redirect.addFlashAttribute("mensaje", "Elegí un cliente y agregá al menos una cancha");
			return "redirect:/reserva/formulario";
		}

		String mensaje = reservaServ.crearReserva(cliente, empleado, detalles);

		// solo si se confirmo, se limpia la reserva que estaba en la session
		if (mensaje.equals("Reserva confirmada correctamente")) {
			session.removeAttribute("clienteReserva");
			session.removeAttribute("detallesReserva");
		}

		redirect.addFlashAttribute("mensaje", mensaje);

		return "redirect:/reserva/formulario";
	}

	@GetMapping("/reserva/factura")
	public String facturaReserva(@RequestParam("id") int id, Model model, RedirectAttributes redirect) {

		Reserva reserva = reservaServ.buscarReserva(id);

		if (reserva == null) {
			redirect.addFlashAttribute("mensaje", "La reserva no existe");
			return "redirect:/reserva/formulario";
		}

		model.addAttribute("reserva", reserva);
		model.addAttribute("detalles", detalleServ.listarDetallesPorReserva(id));

		return "Reserva/FacturaReserva";
	}

	@PostMapping("/reserva/cambiarEstado")
	public String cambiarEstado(@RequestParam("id") int id, RedirectAttributes redirect) {

		redirect.addFlashAttribute("mensaje", reservaServ.cambiarEstado(id));

		return "redirect:/reserva/formulario";
	}

	@PostMapping("/reserva/eliminar")
	public String eliminarReserva(@RequestParam("id") int id, RedirectAttributes redirect) {

		redirect.addFlashAttribute("mensaje", reservaServ.eliminarReserva(id));

		return "redirect:/reserva/formulario";
	}
}
