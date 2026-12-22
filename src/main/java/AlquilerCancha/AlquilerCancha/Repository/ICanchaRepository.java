package AlquilerCancha.AlquilerCancha.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import AlquilerCancha.AlquilerCancha.Entity.Cancha;

@Repository
public interface ICanchaRepository extends JpaRepository<Cancha, Integer> {
	List<Cancha> findByEstadoNombre(String nombre);
	long countByEstadoNombre(String nombre);
}
