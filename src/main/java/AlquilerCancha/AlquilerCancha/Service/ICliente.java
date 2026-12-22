package AlquilerCancha.AlquilerCancha.Service;

import java.util.List;

import AlquilerCancha.AlquilerCancha.Entity.Cliente;

public interface ICliente {

	String crearCliente(Cliente cliente);
	List<Cliente> listarClientes();
	List<Cliente> buscarClientes(String dni);
	Cliente buscarCliente(int id);
	Cliente buscarClientePorDni(String dni);
	String modificarCliente(Cliente cliente);
	String eliminarCliente(int id);
	int contarClientes();
}
