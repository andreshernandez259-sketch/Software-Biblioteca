package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.EmpleadoEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.EmpleadosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpleadoService {
    private final EmpleadosRepository repository;

    @Autowired
    public EmpleadoService(EmpleadosRepository repository) {
        this.repository = repository;
    }

    public List<EmpleadoEntity> findAll() {
        return repository.findAll();
    }

    public EmpleadoEntity save(EmpleadoEntity entity) {
        return repository.save(entity);
    }

    public Optional<EmpleadoEntity> findById(Long id) {
        return repository.findById(id);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
