package AlquilerCancha.AlquilerCancha.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import AlquilerCancha.AlquilerCancha.Entity.Empleado;

@Repository
public interface IEmpleadoRepository extends JpaRepository<Empleado, Integer> {
	Empleado findByDni(String dni);
	List<Empleado> findByDniContaining(String dni);
	long countByEstadoNombre(String nombre);
}
