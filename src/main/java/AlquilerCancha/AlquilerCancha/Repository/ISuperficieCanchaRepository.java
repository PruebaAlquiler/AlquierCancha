package AlquilerCancha.AlquilerCancha.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import AlquilerCancha.AlquilerCancha.Entity.Cancha;
import AlquilerCancha.AlquilerCancha.Entity.SuperficieCancha;

@Repository
public interface ISuperficieCanchaRepository extends JpaRepository<SuperficieCancha, Integer> {
	SuperficieCancha findByNombreIgnoreCase(String nombre);
}
