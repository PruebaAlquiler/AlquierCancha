package AlquilerCancha.AlquilerCancha.Service;

import java.util.List;

import AlquilerCancha.AlquilerCancha.Entity.Empleado;

public interface IEmpleado {

	String crearEmpleado(Empleado empleado);
	List<Empleado> listarEmpleados();
	List<Empleado> buscarEmpleados(String dni);
	Empleado buscarEmpleado(int id);
	String modificarEmpleado(Empleado empleado);
	String cambiarEstado(int id);
	String eliminarEmpleado(int id);
	int contarEmpleadosHabilitados();
	void inicializarDatos();
}
