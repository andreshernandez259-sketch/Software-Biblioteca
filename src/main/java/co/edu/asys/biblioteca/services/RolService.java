package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.RolEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.RolRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RolService extends CrudService<RolEntity> {
    @Autowired
    public RolService(RolRepository repository) {
        super(repository);
    }
}
