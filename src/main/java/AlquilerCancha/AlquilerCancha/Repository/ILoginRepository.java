package AlquilerCancha.AlquilerCancha.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import AlquilerCancha.AlquilerCancha.Entity.Login;

@Repository
public interface ILoginRepository extends JpaRepository<Login, Integer> {
	Login findByUsuarioIgnoreCase(String usuario);
}
