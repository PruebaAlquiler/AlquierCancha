package AlquilerCancha.AlquilerCancha.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import AlquilerCancha.AlquilerCancha.Entity.Rol;

@Repository
public interface IRolRepository extends JpaRepository<Rol, Integer> {
	Rol findByNombre(String nombre);
}
