package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.LibroEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.LIbroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibroService {
    private final LIbroRepository repository;

    @Autowired
    public LibroService(LIbroRepository repository) {
        this.repository = repository;
    }

    public List<LibroEntity> findAll() {
        return repository.findAll();
    }

    public LibroEntity save(LibroEntity entity) {
        return repository.save(entity);
    }

    public Optional<LibroEntity> findById(Long id) {
        return repository.findById(id);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
