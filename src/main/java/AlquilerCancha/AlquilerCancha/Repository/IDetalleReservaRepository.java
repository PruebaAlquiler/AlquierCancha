package AlquilerCancha.AlquilerCancha.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import AlquilerCancha.AlquilerCancha.Entity.Cancha;
import AlquilerCancha.AlquilerCancha.Entity.DetalleReserva;
import AlquilerCancha.AlquilerCancha.Entity.Reserva;

@Repository
public interface IDetalleReservaRepository extends JpaRepository<DetalleReserva, Integer> {
	List<DetalleReserva> findByReserva(Reserva reserva);
	List<DetalleReserva> findByCanchaAndFecha(Cancha cancha, String fecha);
	long countByCancha(Cancha cancha);
}
