package AlquilerCancha.AlquilerCancha.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import AlquilerCancha.AlquilerCancha.Entity.Empleado;
import AlquilerCancha.AlquilerCancha.Service.IEmpleado;
import AlquilerCancha.AlquilerCancha.Service.ILogin;
import jakarta.servlet.http.HttpSession;

@Controller
public class LoginController {

	@Autowired
	ILogin loginServ;

	@Autowired
	IEmpleado empleadoServ;

	@GetMapping("/login")
	public String mostrarLogin(HttpSession session) {

		empleadoServ.inicializarDatos();

		session.removeAttribute("empleadologueado");
		session.removeAttribute("clienteReserva");
		session.removeAttribute("detallesReserva");

		return "Login/Login";
	}

	@PostMapping("/login/ingresar")
	public String ingresar(@RequestParam("usuario") String usuario,
			@RequestParam("contrasenia") String contrasenia, HttpSession session, Model model) {

		Empleado empleadoLogueado = loginServ.autenticar(usuario, contrasenia);

		if (empleadoLogueado != null) {
			session.setAttribute("empleadologueado", empleadoLogueado);
			return "redirect:/menu";
		}

		model.addAttribute("error", "Usuario o contraseña incorrectos");
		return "Login/Login";
	}
}
