package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.TurnoEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.TurnosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TurnoService extends CrudService<TurnoEntity> {
    @Autowired
    public TurnoService(TurnosRepository repository) {
        super(repository);
    }
}
