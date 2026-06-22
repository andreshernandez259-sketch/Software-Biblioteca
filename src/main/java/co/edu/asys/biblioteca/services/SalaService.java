package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.SalaEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.SalasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SalaService extends CrudService<SalaEntity> {
    @Autowired
    public SalaService(SalasRepository repository) {
        super(repository);
    }
}
