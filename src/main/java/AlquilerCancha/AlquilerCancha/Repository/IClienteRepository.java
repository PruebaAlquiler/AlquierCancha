package AlquilerCancha.AlquilerCancha.Repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import AlquilerCancha.AlquilerCancha.Entity.Cliente;

@Repository
public interface IClienteRepository extends JpaRepository<Cliente, Integer> {
	Cliente findByDni(String dni);
	List<Cliente> findByDniContaining(String dni);
}
