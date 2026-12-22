package AlquilerCancha.AlquilerCancha.Service;

import AlquilerCancha.AlquilerCancha.Entity.Empleado;

public interface ILogin {

	// Devuelve el empleado si los datos son correctos y esta habilitado, sino null
	Empleado autenticar(String usuario, String contrasenia);
}
