package co.edu.asys.biblioteca.services;

import co.edu.asys.biblioteca.persistecia.entidades.CiudadEntity;
import co.edu.asys.biblioteca.persistecia.repositorios.CuidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CiudadService extends CrudService<CiudadEntity> {
    @Autowired
    public CiudadService(CuidadRepository repository) {
        super(repository);
    }
}
