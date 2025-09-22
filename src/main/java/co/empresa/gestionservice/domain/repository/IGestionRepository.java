package co.empresa.gestionservice.domain.repository;

import co.empresa.gestionservice.domain.model.Gestion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IGestionRepository extends JpaRepository<Gestion, Long> {
}
