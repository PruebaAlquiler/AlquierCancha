package AlquilerCancha.AlquilerCancha.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import AlquilerCancha.AlquilerCancha.Entity.Direccion;

@Repository
public interface IDireccionRepository extends JpaRepository<Direccion, Integer> {
}
