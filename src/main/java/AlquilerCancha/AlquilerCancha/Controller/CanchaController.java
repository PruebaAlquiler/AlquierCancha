package AlquilerCancha.AlquilerCancha.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import AlquilerCancha.AlquilerCancha.Entity.Cancha;
import AlquilerCancha.AlquilerCancha.Entity.SuperficieCancha;
import AlquilerCancha.AlquilerCancha.Entity.TipoCancha;
import AlquilerCancha.AlquilerCancha.Service.ICancha;

@Controller
public class CanchaController {

	@Autowired
	ICancha canchaServ;

	// Pagina unica: formulario (alta o modificacion) y, debajo, la lista de canchas
	@GetMapping("/cancha/formulario")
	public String formularioCancha(Model model) {

		model.addAttribute("cancha", this.canchaNueva());
		model.addAttribute("listaCanchas", canchaServ.listarCanchas());

		return "Cancha/ControlCancha";
	}

	@GetMapping("/cancha/editar")
	public String editarCancha(@RequestParam("id") int id, Model model, RedirectAttributes redirect) {

		Cancha cancha = canchaServ.buscarCancha(id);

		if (cancha == null) {
			redirect.addFlashAttribute("mensaje", "La cancha no existe");
			return "redirect:/cancha/formulario";
		}

		model.addAttribute("cancha", cancha);
		model.addAttribute("listaCanchas", canchaServ.listarCanchas());

		return "Cancha/ControlCancha";
	}

	@PostMapping("/cancha/crear")
	public String crearCancha(Cancha cancha, RedirectAttributes redirect) {

		redirect.addFlashAttribute("mensaje", canchaServ.crearCancha(cancha));

		return "redirect:/cancha/formulario";
	}

	@PostMapping("/cancha/modificar")
	public String modificarCancha(Cancha cancha, RedirectAttributes redirect) {

		redirect.addFlashAttribute("mensaje", canchaServ.modificarCancha(cancha));

		return "redirect:/cancha/formulario";
	}

	@PostMapping("/cancha/cambiarEstado")
	public String cambiarEstado(@RequestParam("id") int id, RedirectAttributes redirect) {

		redirect.addFlashAttribute("mensaje", canchaServ.cambiarEstado(id));

		return "redirect:/cancha/formulario";
	}

	@PostMapping("/cancha/eliminar")
	public String eliminarCancha(@RequestParam("id") int id, RedirectAttributes redirect) {

		redirect.addFlashAttribute("mensaje", canchaServ.eliminarCancha(id));

		return "redirect:/cancha/formulario";
	}

	// Cancha vacia con su tipo y superficie, para que el formulario pueda mostrarlos
	private Cancha canchaNueva() {

		Cancha cancha = new Cancha();
		cancha.setTipo(new TipoCancha());
		cancha.setSuperficie(new SuperficieCancha());

		return cancha;
	}
}
