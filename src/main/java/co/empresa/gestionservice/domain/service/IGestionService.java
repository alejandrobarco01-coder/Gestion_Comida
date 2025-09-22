package co.empresa.gestionservice.domain.service;

import co.empresa.gestionservice.domain.model.Gestion;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

//interface que define los metodos que se realizan sobre la entidad
public interface IGestionService {
    Gestion save(Gestion gestion);
    void delete(Gestion gestion);
    Gestion findById(Long id);
    Gestion update(Gestion gestion);
    List<Gestion> findAll();
    Page<Gestion> findAll(Pageable pageable);
}
