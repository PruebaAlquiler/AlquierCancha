package AlquilerCancha.AlquilerCancha.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import AlquilerCancha.AlquilerCancha.Service.ICancha;
import AlquilerCancha.AlquilerCancha.Service.ICliente;
import AlquilerCancha.AlquilerCancha.Service.IEmpleado;
import AlquilerCancha.AlquilerCancha.Service.IReserva;

@Controller
public class HomeController {

	@Autowired
	ICliente clienteServ;

	@Autowired
	ICancha canchaServ;

	@Autowired
	IEmpleado empleadoServ;

	@Autowired
	IReserva reservaServ;

	@GetMapping("/")
	public String mostrarInicio() {

		return "redirect:/login";
	}

	@GetMapping("/menu")
	public String mostrarMenu(Model model) {

		model.addAttribute("totalClientes", clienteServ.contarClientes());
		model.addAttribute("totalCanchas", canchaServ.contarCanchasHabilitadas());
		model.addAttribute("totalEmpleados", empleadoServ.contarEmpleadosHabilitados());
		model.addAttribute("totalReservas", reservaServ.contarReservas());

		return "Index";
	}
}
