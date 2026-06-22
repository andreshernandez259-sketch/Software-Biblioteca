package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.UsuarioEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository repository;

    @Autowired
    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<UsuarioEntity> findAll() {
        return repository.findAll();
    }

    public UsuarioEntity save(UsuarioEntity entity) {
        return repository.save(entity);
    }

    public Optional<UsuarioEntity> findById(Long id) {
        return repository.findById(id);
    }

    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
