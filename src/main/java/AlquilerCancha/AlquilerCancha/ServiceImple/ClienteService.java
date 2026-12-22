package AlquilerCancha.AlquilerCancha.ServiceImple;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import AlquilerCancha.AlquilerCancha.Entity.Cliente;
import AlquilerCancha.AlquilerCancha.Entity.Contacto;
import AlquilerCancha.AlquilerCancha.Entity.Direccion;
import AlquilerCancha.AlquilerCancha.Entity.Reserva;
import AlquilerCancha.AlquilerCancha.Repository.IClienteRepository;
import AlquilerCancha.AlquilerCancha.Repository.IContactoRepository;
import AlquilerCancha.AlquilerCancha.Repository.IDetalleReservaRepository;
import AlquilerCancha.AlquilerCancha.Repository.IDireccionRepository;
import AlquilerCancha.AlquilerCancha.Repository.IReservaRepository;
import AlquilerCancha.AlquilerCancha.Service.ICliente;

@Service
public class ClienteService implements ICliente {

	@Autowired
	private IClienteRepository clienteRepo;

	@Autowired
	private IContactoRepository contactoRepo;

	@Autowired
	private IDireccionRepository direccionRepo;

	@Autowired
	private IReservaRepository reservaRepo;

	@Autowired
	private IDetalleReservaRepository detalleRepo;

	@Override
	public String crearCliente(Cliente cliente) {

		if (clienteRepo.findByDni(cliente.getDni()) != null) {
			return "El DNI ya existe";
		}

		if (cliente.getContacto() == null) {
			cliente.setContacto(new Contacto());
		}
		if (cliente.getDireccion() == null) {
			cliente.setDireccion(new Direccion());
		}
		if (cliente.getSaldo() == null) {
			cliente.setSaldo(0.0);
		}

		cliente.setContacto(contactoRepo.save(cliente.getContacto()));
		cliente.setDireccion(direccionRepo.save(cliente.getDireccion()));

		clienteRepo.save(cliente);

		return "Cliente creado";
	}

	@Override
	public List<Cliente> listarClientes() {
		return clienteRepo.findAll();
	}

	@Override
	public List<Cliente> buscarClientes(String dni) {
		return clienteRepo.findByDniContaining(dni);
	}

	@Override
	public Cliente buscarCliente(int id) {
		return clienteRepo.findById(id).orElse(null);
	}

	@Override
	public Cliente buscarClientePorDni(String dni) {
		return clienteRepo.findByDni(dni);
	}

	@Override
	public String modificarCliente(Cliente cliente) {

		Cliente clienteExistente = this.buscarCliente(cliente.getId_cliente());

		if (clienteExistente == null) {
			return "El cliente no existe";
		}

		Cliente otro = clienteRepo.findByDni(cliente.getDni());
		if (otro != null && otro.getId_cliente() != clienteExistente.getId_cliente()) {
			return "El DNI ya existe";
		}

		clienteExistente.setNombre(cliente.getNombre());
		clienteExistente.setApellido(cliente.getApellido());
		clienteExistente.setDni(cliente.getDni());
		clienteExistente.setFecha_Nacimiento(cliente.getFecha_Nacimiento());
		clienteExistente.setProfecion(cliente.getProfecion());
		clienteExistente.setSaldo(cliente.getSaldo() == null ? 0.0 : cliente.getSaldo());

		Contacto contacto = clienteExistente.getContacto();
		if (contacto == null) {
			contacto = new Contacto();
		}
		contacto.setTelefono(cliente.getContacto().getTelefono());
		contacto.setCorreo(cliente.getContacto().getCorreo());
		clienteExistente.setContacto(contactoRepo.save(contacto));

		Direccion direccion = clienteExistente.getDireccion();
		if (direccion == null) {
			direccion = new Direccion();
		}
		direccion.setCalle(cliente.getDireccion().getCalle());
		direccion.setNumero_Calle(cliente.getDireccion().getNumero_Calle());
		direccion.setBarrio(cliente.getDireccion().getBarrio());
		direccion.setCiudad(cliente.getDireccion().getCiudad());
		clienteExistente.setDireccion(direccionRepo.save(direccion));

		clienteRepo.save(clienteExistente);

		return "Cliente modificado";
	}

	@Override
	public String eliminarCliente(int id) {

		Cliente cliente = this.buscarCliente(id);

		if (cliente == null) {
			return "El cliente no existe";
		}

		// primero se borran los detalles y las reservas del cliente
		List<Reserva> reservas = reservaRepo.findByCliente(cliente);
		for (Reserva r : reservas) {
			detalleRepo.deleteAll(detalleRepo.findByReserva(r));
			reservaRepo.delete(r);
		}

		Contacto contacto = cliente.getContacto();
		Direccion direccion = cliente.getDireccion();

		clienteRepo.delete(cliente);

		if (contacto != null) {
			contactoRepo.delete(contacto);
		}
		if (direccion != null) {
			direccionRepo.delete(direccion);
		}

		return "Cliente eliminado";
	}

	@Override
	public int contarClientes() {
		return (int) clienteRepo.count();
	}
}
