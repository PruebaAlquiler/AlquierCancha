package AlquilerCancha.AlquilerCancha.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import AlquilerCancha.AlquilerCancha.Entity.Cliente;
import AlquilerCancha.AlquilerCancha.Entity.Contacto;
import AlquilerCancha.AlquilerCancha.Entity.Direccion;
import AlquilerCancha.AlquilerCancha.Service.ICliente;

@Controller
public class ClienteController {

	@Autowired
	ICliente clienteServ;

	// Pagina unica: formulario (alta o modificacion) y, debajo, la lista de clientes
	@GetMapping("/cliente/formulario")
	public String formularioCliente(Model model) {

		model.addAttribute("cliente", this.clienteNuevo());
		model.addAttribute("listaClientes", clienteServ.listarClientes());

		return "Cliente/ControlCliente";
	}

	// Es la misma pagina, pero con el formulario cargado con los datos del cliente a modificar
	@GetMapping("/cliente/editar")
	public String editarCliente(@RequestParam("id") int id, Model model, RedirectAttributes redirect) {

		Cliente cliente = clienteServ.buscarCliente(id);

		if (cliente == null) {
			redirect.addFlashAttribute("mensaje", "El cliente no existe");
			return "redirect:/cliente/formulario";
		}

		model.addAttribute("cliente", cliente);
		model.addAttribute("listaClientes", clienteServ.listarClientes());

		return "Cliente/ControlCliente";
	}

	@PostMapping("/cliente/crear")
	public String crearCliente(Cliente cliente, RedirectAttributes redirect) {

		redirect.addFlashAttribute("mensaje", clienteServ.crearCliente(cliente));

		return "redirect:/cliente/formulario";
	}

	@PostMapping("/cliente/modificar")
	public String modificarCliente(Cliente cliente, RedirectAttributes redirect) {

		redirect.addFlashAttribute("mensaje", clienteServ.modificarCliente(cliente));

		return "redirect:/cliente/formulario";
	}

	@PostMapping("/cliente/buscar")
	public String buscarCliente(@RequestParam("dni") String dni, Model model) {

		model.addAttribute("cliente", this.clienteNuevo());
		model.addAttribute("listaClientes", clienteServ.buscarClientes(dni));
		model.addAttribute("busqueda", dni);

		return "Cliente/ControlCliente";
	}

	@PostMapping("/cliente/eliminar")
	public String eliminarCliente(@RequestParam("id") int id, RedirectAttributes redirect) {

		redirect.addFlashAttribute("mensaje", clienteServ.eliminarCliente(id));

		return "redirect:/cliente/formulario";
	}

	// Cliente vacio con sus objetos internos, para que el formulario pueda mostrarlos
	private Cliente clienteNuevo() {

		Cliente cliente = new Cliente();
		cliente.setContacto(new Contacto());
		cliente.setDireccion(new Direccion());
		cliente.setSaldo(0.0);

		return cliente;
	}
}
