package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.MunicipioEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.MunicipioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MunicipioService extends CrudService<MunicipioEntity> {
    @Autowired
    public MunicipioService(MunicipioRepository repository) {
        super(repository);
    }
}
