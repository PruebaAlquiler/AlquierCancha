package AlquilerCancha.AlquilerCancha.ServiceImple;

import java.util.List;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import AlquilerCancha.AlquilerCancha.Entity.Contacto;
import AlquilerCancha.AlquilerCancha.Entity.Direccion;
import AlquilerCancha.AlquilerCancha.Entity.Empleado;
import AlquilerCancha.AlquilerCancha.Entity.Estado;
import AlquilerCancha.AlquilerCancha.Entity.Login;
import AlquilerCancha.AlquilerCancha.Entity.Reserva;
import AlquilerCancha.AlquilerCancha.Entity.Rol;
import AlquilerCancha.AlquilerCancha.Repository.IContactoRepository;
import AlquilerCancha.AlquilerCancha.Repository.IDetalleReservaRepository;
import AlquilerCancha.AlquilerCancha.Repository.IDireccionRepository;
import AlquilerCancha.AlquilerCancha.Repository.IEmpleadoRepository;
import AlquilerCancha.AlquilerCancha.Repository.IEstadoRepository;
import AlquilerCancha.AlquilerCancha.Repository.ILoginRepository;
import AlquilerCancha.AlquilerCancha.Repository.IReservaRepository;
import AlquilerCancha.AlquilerCancha.Repository.IRolRepository;
import AlquilerCancha.AlquilerCancha.Service.IEmpleado;

@Service
public class EmpleadoService implements IEmpleado {

	@Autowired
	private IEmpleadoRepository empleadoRepo;

	@Autowired
	private ILoginRepository loginRepo;

	@Autowired
	private IRolRepository rolRepo;

	@Autowired
	private IEstadoRepository estadoRepo;

	@Autowired
	private IContactoRepository contactoRepo;

	@Autowired
	private IDireccionRepository direccionRepo;

	@Autowired
	private IReservaRepository reservaRepo;

	@Autowired
	private IDetalleReservaRepository detalleRepo;

	@Override
	public String crearEmpleado(Empleado empleado) {

		Login login = empleado.getLogin();

		if (login == null || login.getUsuario() == null || login.getContrasenia() == null
				|| login.getRol() == null || login.getRol().getNombre() == null) {
			return "Faltan los datos de acceso";
		}

		if (loginRepo.findByUsuarioIgnoreCase(login.getUsuario()) != null) {
			return "El usuario ya existe";
		}
		if (empleadoRepo.findByDni(empleado.getDni()) != null) {
			return "El DNI ya existe";
		}

		if (empleado.getContacto() == null) {
			empleado.setContacto(new Contacto());
		}
		if (empleado.getDireccion() == null) {
			empleado.setDireccion(new Direccion());
		}

		login.setRol(this.buscarOCrearRol(login.getRol().getNombre()));
		login.setContrasenia(BCrypt.hashpw(login.getContrasenia(), BCrypt.gensalt()));

		empleado.setLogin(loginRepo.save(login));
		empleado.setContacto(contactoRepo.save(empleado.getContacto()));
		empleado.setDireccion(direccionRepo.save(empleado.getDireccion()));
		empleado.setEstado(this.buscarOCrearEstado("Habilitado"));

		empleadoRepo.save(empleado);

		return "Empleado creado";
	}

	@Override
	public List<Empleado> listarEmpleados() {
		return empleadoRepo.findAll();
	}

	@Override
	public List<Empleado> buscarEmpleados(String dni) {
		return empleadoRepo.findByDniContaining(dni);
	}

	@Override
	public Empleado buscarEmpleado(int id) {
		return empleadoRepo.findById(id).orElse(null);
	}

	@Override
	public String modificarEmpleado(Empleado empleado) {

		Empleado empleadoExistente = this.buscarEmpleado(empleado.getId_empleado());

		if (empleadoExistente == null) {
			return "El empleado no existe";
		}

		Empleado otro = empleadoRepo.findByDni(empleado.getDni());
		if (otro != null && otro.getId_empleado() != empleadoExistente.getId_empleado()) {
			return "El DNI ya existe";
		}

		Login loginExistente = empleadoExistente.getLogin();
		Login otroLogin = loginRepo.findByUsuarioIgnoreCase(empleado.getLogin().getUsuario());
		if (otroLogin != null && otroLogin.getId_login() != loginExistente.getId_login()) {
			return "El usuario ya existe";
		}

		empleadoExistente.setNombre(empleado.getNombre());
		empleadoExistente.setApellido(empleado.getApellido());
		empleadoExistente.setDni(empleado.getDni());
		empleadoExistente.setFecha_nacimiento(empleado.getFecha_nacimiento());

		Contacto contacto = empleadoExistente.getContacto();
		contacto.setTelefono(empleado.getContacto().getTelefono());
		contacto.setCorreo(empleado.getContacto().getCorreo());
		contactoRepo.save(contacto);

		Direccion direccion = empleadoExistente.getDireccion();
		direccion.setCalle(empleado.getDireccion().getCalle());
		direccion.setNumero_Calle(empleado.getDireccion().getNumero_Calle());
		direccion.setBarrio(empleado.getDireccion().getBarrio());
		direccion.setCiudad(empleado.getDireccion().getCiudad());
		direccionRepo.save(direccion);

		loginExistente.setUsuario(empleado.getLogin().getUsuario());
		loginExistente.setRol(this.buscarOCrearRol(empleado.getLogin().getRol().getNombre()));

		// si no se escribe una contraseña nueva se mantiene la anterior
		String nuevaContrasenia = empleado.getLogin().getContrasenia();
		if (nuevaContrasenia != null && !nuevaContrasenia.isEmpty()) {
			loginExistente.setContrasenia(BCrypt.hashpw(nuevaContrasenia, BCrypt.gensalt()));
		}
		loginRepo.save(loginExistente);

		empleadoRepo.save(empleadoExistente);

		return "Empleado modificado";
	}

	@Override
	public String cambiarEstado(int id) {

		Empleado empleado = this.buscarEmpleado(id);

		if (empleado == null) {
			return "El empleado no existe";
		}

		String nuevo = "Habilitado".equals(empleado.getEstado().getNombre()) ? "Inhabilitado" : "Habilitado";
		empleado.setEstado(this.buscarOCrearEstado(nuevo));
		empleadoRepo.save(empleado);

		return "El empleado quedó " + nuevo;
	}

	@Override
	public String eliminarEmpleado(int id) {

		Empleado empleado = this.buscarEmpleado(id);

		if (empleado == null) {
			return "El empleado no existe";
		}

		// primero se borran los detalles y las reservas que atendio el empleado
		List<Reserva> reservas = reservaRepo.findByEmpleado(empleado);
		for (Reserva r : reservas) {
			detalleRepo.deleteAll(detalleRepo.findByReserva(r));
			reservaRepo.delete(r);
		}

		Contacto contacto = empleado.getContacto();
		Direccion direccion = empleado.getDireccion();
		Login login = empleado.getLogin();

		empleadoRepo.delete(empleado);

		if (contacto != null) {
			contactoRepo.delete(contacto);
		}
		if (direccion != null) {
			direccionRepo.delete(direccion);
		}
		if (login != null) {
			loginRepo.delete(login);
		}

		return "Empleado eliminado";
	}

	@Override
	public int contarEmpleadosHabilitados() {
		return (int) empleadoRepo.countByEstadoNombre("Habilitado");
	}

	// Crea el administrador inicial si todavia no hay ningun empleado (usuario: admin / contraseña: admin123)
	@Override
	public void inicializarDatos() {

		if (empleadoRepo.count() == 0) {

			Login login = new Login();
			login.setUsuario("admin");
			login.setContrasenia(BCrypt.hashpw("admin123", BCrypt.gensalt()));
			login.setRol(this.buscarOCrearRol("ADMIN"));
			login = loginRepo.save(login);

			Empleado admin = new Empleado();
			admin.setNombre("Super");
			admin.setApellido("Administrador");
			admin.setDni("0");
			admin.setEstado(this.buscarOCrearEstado("Habilitado"));
			admin.setLogin(login);
			admin.setFecha_nacimiento("");

			Contacto contacto = new Contacto();
			contacto.setTelefono("");
			contacto.setCorreo("");
			admin.setContacto(contactoRepo.save(contacto));

			Direccion direccion = new Direccion();
			direccion.setCalle("");
			direccion.setNumero_Calle("");
			direccion.setBarrio("");
			direccion.setCiudad("");
			admin.setDireccion(direccionRepo.save(direccion));

			empleadoRepo.save(admin);
		}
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

	private Rol buscarOCrearRol(String nombre) {

		Rol rol = rolRepo.findByNombre(nombre);

		if (rol == null) {
			rol = new Rol();
			rol.setNombre(nombre);
			rol = rolRepo.save(rol);
		}
		return rol;
	}
}
