package AlquilerCancha.AlquilerCancha.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import AlquilerCancha.AlquilerCancha.Entity.Estado;

@Repository
public interface IEstadoRepository extends JpaRepository<Estado, Integer> {
	Estado findByNombre(String nombre);
}
