package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.BibliotecaEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.BibliotecaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BibliotecaService extends CrudService<BibliotecaEntity> {
    @Autowired
    public BibliotecaService(BibliotecaRepository repository) {
        super(repository);
    }
}
