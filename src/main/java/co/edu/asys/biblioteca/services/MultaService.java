package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.MultaEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.MultasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MultaService extends CrudService<MultaEntity> {
    @Autowired
    public MultaService(MultasRepository repository) {
        super(repository);
    }
}
