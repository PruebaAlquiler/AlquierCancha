package AlquilerCancha.AlquilerCancha.ServiceImple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import AlquilerCancha.AlquilerCancha.Entity.Cancha;
import AlquilerCancha.AlquilerCancha.Entity.Estado;
import AlquilerCancha.AlquilerCancha.Entity.SuperficieCancha;
import AlquilerCancha.AlquilerCancha.Entity.TipoCancha;
import AlquilerCancha.AlquilerCancha.Repository.ICanchaRepository;
import AlquilerCancha.AlquilerCancha.Repository.IDetalleReservaRepository;
import AlquilerCancha.AlquilerCancha.Repository.IEstadoRepository;
import AlquilerCancha.AlquilerCancha.Repository.ISuperficieCanchaRepository;
import AlquilerCancha.AlquilerCancha.Repository.ITipoCanchaRepository;
import AlquilerCancha.AlquilerCancha.Service.ICancha;

@Service
public class CanchaService implements ICancha {

	@Autowired
	private ICanchaRepository canchaRepo;

	@Autowired
	private ITipoCanchaRepository tipoRepo;

	@Autowired
	private ISuperficieCanchaRepository superficieRepo;

	@Autowired
	private IEstadoRepository estadoRepo;

	@Autowired
	private IDetalleReservaRepository detalleRepo;

	@Override
	public String crearCancha(Cancha cancha) {

		cancha.setTipo(this.buscarOCrearTipo(cancha.getTipo()));
		cancha.setSuperficie(this.buscarOCrearSuperficie(cancha.getSuperficie()));
		cancha.setEstado(this.buscarOCrearEstado("Habilitado"));

		canchaRepo.save(cancha);

		return "Cancha creada";
	}

	@Override
	public List<Cancha> listarCanchas() {
		return canchaRepo.findAll();
	}

	@Override
	public List<Cancha> listarCanchasHabilitadas() {
		return canchaRepo.findByEstadoNombre("Habilitado");
	}

	@Override
	public Cancha buscarCancha(int id) {
		return canchaRepo.findById(id).orElse(null);
	}

	@Override
	public String modificarCancha(Cancha cancha) {

		Cancha canchaExistente = this.buscarCancha(cancha.getId_cancha());

		if (canchaExistente == null) {
			return "La cancha no existe";
		}

		canchaExistente.setNombre(cancha.getNombre());
		canchaExistente.setPrecio(cancha.getPrecio());

		// El tipo y la superficie se buscan por nombre y, si no existen, se crean
		canchaExistente.setTipo(this.buscarOCrearTipo(cancha.getTipo()));
		canchaExistente.setSuperficie(this.buscarOCrearSuperficie(cancha.getSuperficie()));

		canchaRepo.save(canchaExistente);

		return "Cancha modificada";
	}

	@Override
	public String cambiarEstado(int id) {

		Cancha cancha = this.buscarCancha(id);

		if (cancha == null) {
			return "La cancha no existe";
		}

		String nuevo = "Habilitado".equals(cancha.getEstado().getNombre()) ? "Inhabilitado" : "Habilitado";
		cancha.setEstado(this.buscarOCrearEstado(nuevo));
		canchaRepo.save(cancha);

		return "La cancha quedó " + nuevo;
	}

	@Override
	public String eliminarCancha(int id) {

		Cancha cancha = this.buscarCancha(id);

		if (cancha == null) {
			return "La cancha no existe";
		}

		long usos = detalleRepo.countByCancha(cancha);

		if (usos > 0) {
			cancha.setEstado(this.buscarOCrearEstado("Inhabilitado"));
			canchaRepo.save(cancha);
			return "No se puede eliminar: la cancha ya fue usada en " + usos + " reservas. Se la inhabilitó";
		}

		canchaRepo.delete(cancha);
		return "Cancha eliminada";
	}

	@Override
	public int contarCanchasHabilitadas() {
		return (int) canchaRepo.countByEstadoNombre("Habilitado");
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

	private TipoCancha buscarOCrearTipo(TipoCancha tipo) {

		TipoCancha tipoExistente = tipoRepo.findByNombreIgnoreCase(tipo.getNombre().trim());

		if (tipoExistente == null) {
			tipo.setNombre(tipo.getNombre().trim());
			tipoExistente = tipoRepo.save(tipo);
		}
		return tipoExistente;
	}

	private SuperficieCancha buscarOCrearSuperficie(SuperficieCancha superficie) {

		SuperficieCancha superficieExistente = superficieRepo.findByNombreIgnoreCase(superficie.getNombre().trim());

		if (superficieExistente == null) {
			superficie.setNombre(superficie.getNombre().trim());
			superficieExistente = superficieRepo.save(superficie);
		}
		return superficieExistente;
	}
}
