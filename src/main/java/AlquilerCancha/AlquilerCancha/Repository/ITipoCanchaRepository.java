package AlquilerCancha.AlquilerCancha.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import AlquilerCancha.AlquilerCancha.Entity.Cancha;
import AlquilerCancha.AlquilerCancha.Entity.TipoCancha;

@Repository
public interface ITipoCanchaRepository extends JpaRepository<TipoCancha, Integer> {
	TipoCancha findByNombreIgnoreCase(String nombre);
}
