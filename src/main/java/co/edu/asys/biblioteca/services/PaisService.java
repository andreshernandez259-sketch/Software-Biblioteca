package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.PaisEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.PaisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PaisService extends CrudService<PaisEntity> {
    @Autowired
    public PaisService(PaisRepository repository) {
        super(repository);
    }
}
