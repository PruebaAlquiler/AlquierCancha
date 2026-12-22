package AlquilerCancha.AlquilerCancha.Service;

import java.util.List;

import AlquilerCancha.AlquilerCancha.Entity.Cancha;

public interface ICancha {

	String crearCancha(Cancha cancha);
	List<Cancha> listarCanchas();
	List<Cancha> listarCanchasHabilitadas();
	Cancha buscarCancha(int id);
	String modificarCancha(Cancha cancha);
	String cambiarEstado(int id);
	String eliminarCancha(int id);
	int contarCanchasHabilitadas();
}
