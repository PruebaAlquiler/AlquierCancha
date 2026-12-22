package AlquilerCancha.AlquilerCancha.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import AlquilerCancha.AlquilerCancha.Entity.Contacto;
import AlquilerCancha.AlquilerCancha.Entity.Direccion;
import AlquilerCancha.AlquilerCancha.Entity.Empleado;
import AlquilerCancha.AlquilerCancha.Entity.Login;
import AlquilerCancha.AlquilerCancha.Entity.Rol;
import AlquilerCancha.AlquilerCancha.Service.IEmpleado;
import jakarta.servlet.http.HttpSession;

@Controller
public class EmpleadoController {

	@Autowired
	IEmpleado empleadoServ;

	// Pagina unica: formulario (alta o modificacion) y, debajo, la lista de empleados
	@GetMapping("/empleado/formulario")
	public String formularioEmpleado(Model model) {

		model.addAttribute("empleado", this.empleadoNuevo());
		model.addAttribute("listaEmpleados", empleadoServ.listarEmpleados());

		return "Empleado/ControlEmpleado";
	}

	@GetMapping("/empleado/editar")
	public String editarEmpleado(@RequestParam("id") int id, Model model, RedirectAttributes redirect) {

		Empleado empleado = empleadoServ.buscarEmpleado(id);

		if (empleado == null) {
			redirect.addFlashAttribute("mensaje", "El empleado no existe");
			return "redirect:/empleado/formulario";
		}

		model.addAttribute("empleado", empleado);
		model.addAttribute("listaEmpleados", empleadoServ.listarEmpleados());

		return "Empleado/ControlEmpleado";
	}

	@PostMapping("/empleado/crear")
	public String crearEmpleado(Empleado empleado, RedirectAttributes redirect) {

		redirect.addFlashAttribute("mensaje", empleadoServ.crearEmpleado(empleado));

		return "redirect:/empleado/formulario";
	}

	@PostMapping("/empleado/modificar")
	public String modificarEmpleado(Empleado empleado, RedirectAttributes redirect) {

		redirect.addFlashAttribute("mensaje", empleadoServ.modificarEmpleado(empleado));

		return "redirect:/empleado/formulario";
	}

	@PostMapping("/empleado/buscar")
	public String buscarEmpleado(@RequestParam("dni") String dni, Model model) {

		model.addAttribute("empleado", this.empleadoNuevo());
		model.addAttribute("listaEmpleados", empleadoServ.buscarEmpleados(dni));
		model.addAttribute("busqueda", dni);

		return "Empleado/ControlEmpleado";
	}

	@PostMapping("/empleado/cambiarEstado")
	public String cambiarEstado(@RequestParam("id") int id, HttpSession session, RedirectAttributes redirect) {

		Empleado logueado = (Empleado) session.getAttribute("empleadologueado");

		if (logueado != null && logueado.getId_empleado() == id) {
			redirect.addFlashAttribute("mensaje", "No podés cambiar el estado de tu propio usuario");
			return "redirect:/empleado/formulario";
		}

		redirect.addFlashAttribute("mensaje", empleadoServ.cambiarEstado(id));

		return "redirect:/empleado/formulario";
	}

	@PostMapping("/empleado/eliminar")
	public String eliminarEmpleado(@RequestParam("id") int id, HttpSession session, RedirectAttributes redirect) {

		Empleado logueado = (Empleado) session.getAttribute("empleadologueado");

		if (logueado != null && logueado.getId_empleado() == id) {
			redirect.addFlashAttribute("mensaje", "No podés eliminar tu propio usuario");
			return "redirect:/empleado/formulario";
		}

		redirect.addFlashAttribute("mensaje", empleadoServ.eliminarEmpleado(id));

		return "redirect:/empleado/formulario";
	}

	// Empleado vacio con sus objetos internos, para que el formulario pueda mostrarlos
	private Empleado empleadoNuevo() {

		Login login = new Login();
		login.setRol(new Rol());

		Empleado empleado = new Empleado();
		empleado.setLogin(login);
		empleado.setContacto(new Contacto());
		empleado.setDireccion(new Direccion());

		return empleado;
	}
}
