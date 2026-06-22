package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.CategoriaEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoriaService {
    private final CategoriaRepository repository;

    @Autowired
    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public List<CategoriaEntity> findAll() {
        return repository.findAll();
    }

    public CategoriaEntity save(CategoriaEntity entity) {
        return repository.save(entity);
    }

    public Optional<CategoriaEntity> findById(Long id) {
        return repository.findById(id);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
