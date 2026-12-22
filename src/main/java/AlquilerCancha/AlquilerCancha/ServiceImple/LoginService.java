package AlquilerCancha.AlquilerCancha.ServiceImple;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import AlquilerCancha.AlquilerCancha.Entity.Empleado;
import AlquilerCancha.AlquilerCancha.Entity.Login;
import AlquilerCancha.AlquilerCancha.Repository.ILoginRepository;
import AlquilerCancha.AlquilerCancha.Service.ILogin;

@Service
public class LoginService implements ILogin {

	@Autowired
	private ILoginRepository loginRepo;

	@Override
	public Empleado autenticar(String usuario, String contrasenia) {

		Login login = loginRepo.findByUsuarioIgnoreCase(usuario);

		if (login == null) {
			return null;
		}

		if (!BCrypt.checkpw(contrasenia, login.getContrasenia())) {
			return null;
		}

		Empleado empleado = login.getEmpleado();

		// un empleado inhabilitado no puede ingresar
		if (empleado == null || empleado.getEstado() == null
				|| "Inhabilitado".equals(empleado.getEstado().getNombre())) {
			return null;
		}

		return empleado;
	}
}
