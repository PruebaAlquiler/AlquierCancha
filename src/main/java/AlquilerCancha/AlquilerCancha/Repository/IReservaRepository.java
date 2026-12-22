package AlquilerCancha.AlquilerCancha.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import AlquilerCancha.AlquilerCancha.Entity.Cliente;
import AlquilerCancha.AlquilerCancha.Entity.Empleado;
import AlquilerCancha.AlquilerCancha.Entity.Reserva;

@Repository
public interface IReservaRepository extends JpaRepository<Reserva, Integer> {
	List<Reserva> findByCliente(Cliente cliente);
	List<Reserva> findByEmpleado(Empleado empleado);
}
