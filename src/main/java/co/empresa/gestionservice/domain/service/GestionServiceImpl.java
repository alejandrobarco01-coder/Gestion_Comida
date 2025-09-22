package co.empresa.gestionservice.domain.service;


import co.empresa.gestionservice.domain.model.Gestion;
import co.empresa.gestionservice.domain.repository.IGestionRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

//Clse que implementa los metodos para realizar las operaciones de negocio sobre la entidad
@Service
public class GestionServiceImpl implements IGestionService {
    private final IGestionRepository iGestionRepository;

    public GestionServiceImpl(IGestionRepository iGestionRepository) {
        this.iGestionRepository = iGestionRepository;
    }

    @Override
    @Transactional
    public Gestion save(Gestion gestion) {
        return iGestionRepository.save(gestion);
    }

    @Override
    public void delete(Gestion gestion) {
        iGestionRepository.delete(gestion);
    }

    @Override
    public Gestion findById(Long id) {
        return iGestionRepository.findById(id).orElse(null);
    }

    @Override
    public Gestion update(Gestion gestion) {
        return iGestionRepository.save(gestion);
    }

    @Override
    public List<Gestion> findAll() {
        return iGestionRepository.findAll();
    }


    @Override
    public Page<Gestion> findAll(Pageable pageable) {
        return iGestionRepository.findAll(pageable);
    }
}
