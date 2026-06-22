package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.ReseñaEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.ReseñasRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ResenaService extends CrudService<ReseñaEntity> {
    @Autowired
    public ResenaService(ReseñasRepository repository) {
        super(repository);
    }
}
