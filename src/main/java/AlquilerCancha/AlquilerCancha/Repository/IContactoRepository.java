package AlquilerCancha.AlquilerCancha.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import AlquilerCancha.AlquilerCancha.Entity.Contacto;

@Repository
public interface IContactoRepository extends JpaRepository<Contacto, Integer> {
}
